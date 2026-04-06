package com.desarrollo.complexivo_taller_app.controllers;

import com.desarrollo.complexivo_taller_app.models.Especialistas;
import com.desarrollo.complexivo_taller_app.services.EspecialistaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.stream.Collectors;

@Controller
@RequestMapping("/especialistas") // 🔥 MUY IMPORTANTE
public class EspecialistaController {

    @Autowired
    EspecialistaService especialistaService;

    @GetMapping("")
    public String homeEspecialistas(Model model, Authentication authentication){

        String role = authentication.getAuthorities().stream()
                .map(GrantedAuthority::getAuthority)
                .filter(auth -> auth != null && auth.startsWith("ROLE_"))
                .collect(Collectors.joining(","));

        model.addAttribute("role", role);
        model.addAttribute("especialistas", especialistaService.getAllEspecialistas());

        return "especialista/home";
    }

    @GetMapping("/add")
    public String getFormEspecialista(Model model){
        model.addAttribute("especialista", new Especialistas());
        return "especialista/add-especialista";
    }

    @PostMapping("/add")
    public String addEspecialista(@ModelAttribute Especialistas especialista){
        especialistaService.saveEspecialista(especialista);
        return "redirect:/especialistas";
    }

    @GetMapping("/edit/{id}")
    public String getFormEspecialistaEdit(@PathVariable Long id, Model model){
        Especialistas especialista = especialistaService.getEspecialistaById(id).orElseThrow();

        model.addAttribute("especialista", especialista);
        return "especialista/add-especialista";
    }

    @PostMapping("/edit/{id}")
    public String editEspecialista(@PathVariable Long id, @ModelAttribute Especialistas especialista){
        Especialistas existente = especialistaService.getEspecialistaById(id).orElseThrow();
        existente.setNombre(especialista.getNombre());
        especialistaService.saveEspecialista(existente);

        return "redirect:/especialistas";
    }

    @PostMapping("/delete/{id}")
    public String deleteEspecialista(@PathVariable Long id){
        especialistaService.deleteEspecialista(id);
        return "redirect:/especialistas";
    }
}