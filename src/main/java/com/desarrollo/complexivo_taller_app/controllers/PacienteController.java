package com.desarrollo.complexivo_taller_app.controllers;

import com.desarrollo.complexivo_taller_app.models.Paciente;
import com.desarrollo.complexivo_taller_app.models.Especialistas;
import com.desarrollo.complexivo_taller_app.services.EspecialistaService;
import com.desarrollo.complexivo_taller_app.services.PacienteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.Objects;
import java.util.stream.Collectors;

@Controller
public class PacienteController {

    @Autowired
    EspecialistaService especialistaService;

    @Autowired
    PacienteService pacienteService;

    @GetMapping("/pacientes")
    public String home(Model model, Authentication authentication){
        String role = authentication.getAuthorities().stream()
                .map(GrantedAuthority::getAuthority)
                .filter(Objects::nonNull)
                .filter(auth -> auth.startsWith("ROLE_"))
                .collect(Collectors.joining(","));

        model.addAttribute("role", role);
        model.addAttribute("pacientes", pacienteService.getAllPacientes());

        return "paciente/home";
    }

    @GetMapping("/add-paciente")
    public String getFormPaciente(Model model){
        model.addAttribute("paciente", new Paciente());
        model.addAttribute("especialistas", especialistaService.getAllEspecialistas());

        return "paciente/add-paciente";
    }

    @PostMapping("/add-paciente")
    public String addPaciente(@ModelAttribute Paciente paciente){
        if (paciente.getEspecialista() != null && paciente.getEspecialista().getId() != null) {
            Especialistas esp = especialistaService.getEspecialistaById(paciente.getEspecialista().getId()).orElse(null);
            paciente.setEspecialista(esp);
        } else {
            paciente.setEspecialista(null);
        }

        pacienteService.savePaciente(paciente);
        return "redirect:/pacientes";
    }

    @GetMapping("/paciente/edit/{id}")
    public String getFormPacienteEdit(@PathVariable Long id, Model model){
        Paciente paciente = pacienteService.getPacienteById(id).orElseThrow();

        model.addAttribute("paciente", paciente);
        model.addAttribute("especialistas", especialistaService.getAllEspecialistas());

        return "paciente/add-paciente";
    }

    @PostMapping("/paciente/edit/{id}")
    public String editPaciente(@PathVariable Long id, @ModelAttribute Paciente paciente){
        Paciente existente = pacienteService.getPacienteById(id).orElseThrow();
        existente.setNombre(paciente.getNombre());
        existente.setEdad(paciente.getEdad());
        existente.setCedula(paciente.getCedula());
        existente.setSintomas(paciente.getSintomas());
        existente.setDiagnostico(paciente.getDiagnostico());

        if (paciente.getEspecialista() != null && paciente.getEspecialista().getId() != null) {
            Especialistas esp = especialistaService.getEspecialistaById(paciente.getEspecialista().getId()).orElse(null);
            existente.setEspecialista(esp);
        } else {
            existente.setEspecialista(null);
        }

        pacienteService.savePaciente(existente);

        return "redirect:/pacientes";
    }

    @PostMapping("/paciente/delete/{id}")
    public String deletePaciente(@PathVariable Long id){
        pacienteService.deletePaciente(id);
        return "redirect:/pacientes";
    }
}