package com.desarrollo.complexivo_taller_app.repository;

import com.desarrollo.complexivo_taller_app.models.Paciente;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PacienteRepository extends JpaRepository <Paciente, Long> {
}
