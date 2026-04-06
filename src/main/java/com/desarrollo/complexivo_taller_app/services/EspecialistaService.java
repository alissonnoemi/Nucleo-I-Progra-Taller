package com.desarrollo.complexivo_taller_app.services;
import com.desarrollo.complexivo_taller_app.models.Especialistas;
import com.desarrollo.complexivo_taller_app.repository.EspecialistaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class EspecialistaService {

    @Autowired
    EspecialistaRepository especialistaRepository;

    public Especialistas saveEspecialista(Especialistas especialista){
        return this.especialistaRepository.save(especialista);
    }

    public List<Especialistas> getAllEspecialistas(){
        return this.especialistaRepository.findAll();
    }

    public Optional<Especialistas> getEspecialistaById(Long id){
        return this.especialistaRepository.findById(id);
    }

    public void deleteEspecialista(Long id){
        this.especialistaRepository.deleteById(id);
    }
}