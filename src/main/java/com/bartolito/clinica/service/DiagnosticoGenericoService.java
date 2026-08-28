package com.bartolito.clinica.service;

import com.bartolito.clinica.repository.DiagnosticoGenericoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class DiagnosticoGenericoService {

    @Autowired
    private DiagnosticoGenericoRepository repository;

    // =========================================
    // DIAGNÓSTICOS
    // =========================================
    public List<Map<String, Object>> listarDiagnosticos(
            String palabraClave
    ) {
        return repository.listarDiagnosticos(palabraClave);
    }

    // =========================================
    // GENÉRICOS POR DIAGNÓSTICO
    // =========================================
    public List<Map<String, Object>> listarGenericosPorDiagnostico(
            String palabraClave,
            String diacod
    ) {
        return repository.listarGenericosPorDiagnostico(palabraClave, diacod);
    }

    // =========================================
    // GENÉRICOS RELACIONADOS A DIAGNÓSTICO
    // =========================================
    public List<Map<String, Object>> listarGenericosDiagnostico(
            String diacod
    ) {
        return repository.listarGenericosDiagnostico(diacod);
    }

    // =========================================
    // GUARDAR RELACIÓN GENÉRICO-DIAGNÓSTICO
    // =========================================
    public Map<String, Object> guardarRelacionGenericoDiagnostico(
            String diacod,
            String codgen,
            String original,
            String anotaciones
    ) {
        return repository.guardarRelacionGenericoDiagnostico(
                diacod,
                codgen,
                original,
                anotaciones
        );
    }

    // =========================================
    // ELIMINAR RELACIÓN GENÉRICO-DIAGNÓSTICO
    // =========================================
    public Map<String, Object> eliminarRelacionGenericoDiagnostico(
            String diacod,
            String codgen
    ) {
        return repository.eliminarRelacionGenericoDiagnostico(diacod, codgen);
    }

    // =========================================
    // GUARDAR GENERICOS DIAGNOSTICO MULTIPLE
    // =========================================
    public List<Map<String, Object>> guardarGenericoDiagnosticoMulti(
            String diacod,
            String codgenList,
            String anotaciones
    ) {

        return repository.guardarGenericoDiagnosticoMulti(
                diacod,
                codgenList,
                anotaciones
        );
    }

    // =========================================
    // ELIMINAR MULTIPLES RELACIONES
    // =========================================
    public List<Map<String, Object>> eliminarMultiplesRelacionesDiagnosticoGenerico(
            String diacod,
            String codgenList
    ) {

        return repository.eliminarMultiplesRelacionesDiagnosticoGenerico(
                diacod,
                codgenList
        );
    }
}
