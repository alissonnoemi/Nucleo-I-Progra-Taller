package com.desarrollo.complexivo_taller_app.services;

import com.desarrollo.complexivo_taller_app.models.Paciente;
import com.desarrollo.complexivo_taller_app.repository.PacienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PacienteService {

    @Autowired
    PacienteRepository pacienteRepository;

    public Paciente savePaciente(Paciente paciente){
        return this.pacienteRepository.save(paciente);
    }

    public List<Paciente> getAllPacientes(){
        return this.pacienteRepository.findAll();
    }

    public Optional<Paciente> getPacienteById(Long id){
        return this.pacienteRepository.findById(id);
    }

    public void deletePaciente(Long id){
        this.pacienteRepository.deleteById(id);
    }
}