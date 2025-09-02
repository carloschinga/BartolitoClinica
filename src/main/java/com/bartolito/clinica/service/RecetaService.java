package com.bartolito.clinica.service;

import com.bartolito.clinica.repository.RecetaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class RecetaService {

    @Autowired
    private RecetaRepository recetaRepository;

    public String listarMedicos() {
        return recetaRepository.listarMedicos();
    }

    public String listarServicios() {
        return recetaRepository.listarServicios();
    }

    public String listarMedicosPorServicios(List<String> servicios) {
        return recetaRepository.listarMedicosPorServicios(servicios);
    }

    public String listarDiagnosticos(String paciente, List<String> servicios, List<String> medicos, LocalDate fechaInicio, LocalDate fechaFin) {
        return recetaRepository.listarDiagnosticos(paciente, servicios, medicos, fechaInicio, fechaFin);
    }

}
