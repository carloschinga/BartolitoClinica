package com.bartolito.clinica.controller;

import com.bartolito.clinica.service.DiagnosticoGenericoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/petitorio/diagnostico")
public class DiagnosticoGenericoController {

    @Autowired
    private DiagnosticoGenericoService service;

    // =========================================
    // DIAGNÓSTICOS
    // =========================================
    @PostMapping("/listarDiagnosticos")
    public ResponseEntity<?> listarDiagnosticos(
            @RequestBody Map<String, Object> request
    ) {
        String palabraClave = request.get("palabraClave") != null
                ? request.get("palabraClave").toString()
                : null;

        List<Map<String, Object>> result = service.listarDiagnosticos(palabraClave);
        return ResponseEntity.ok(result);
    }

    // =========================================
    // GENÉRICOS POR DIAGNÓSTICO
    // =========================================
    @PostMapping("/listarGenericosPorDiagnostico")
    public ResponseEntity<?> listarGenericosPorDiagnostico(
            @RequestBody Map<String, Object> request
    ) {
        String palabraClave = request.get("palabraClave") != null
                ? request.get("palabraClave").toString()
                : null;

        String diacod = request.get("diacod") != null
                ? request.get("diacod").toString()
                : null;

        List<Map<String, Object>> result = service.listarGenericosPorDiagnostico(
                palabraClave,
                diacod
        );
        return ResponseEntity.ok(result);
    }

    // =========================================
    // GENÉRICOS RELACIONADOS A DIAGNÓSTICO
    // =========================================
    @PostMapping("/listarGenericosDiagnostico")
    public ResponseEntity<?> listarGenericosDiagnostico(
            @RequestBody Map<String, Object> request
    ) {
        String diacod = request.get("diacod").toString();

        List<Map<String, Object>> result = service.listarGenericosDiagnostico(diacod);
        return ResponseEntity.ok(result);
    }

    // =========================================
    // GUARDAR RELACIÓN GENÉRICO-DIAGNÓSTICO
    // =========================================
    @PostMapping("/guardarRelacionGenericoDiagnostico")
    public ResponseEntity<?> guardarRelacionGenericoDiagnostico(
            @RequestBody Map<String, Object> request
    ) {
        String diacod = request.get("diacod").toString();
        String codgen = request.get("codgen").toString();
        String original = request.get("original") != null
                ? request.get("original").toString()
                : null;
        String anotaciones = request.get("anotaciones") != null
                ? request.get("anotaciones").toString()
                : null;

        Map<String, Object> result = service.guardarRelacionGenericoDiagnostico(
                diacod,
                codgen,
                original,
                anotaciones
        );
        return ResponseEntity.ok(result);
    }

    // =========================================
    // ELIMINAR RELACIÓN GENÉRICO-DIAGNÓSTICO
    // =========================================
    @PostMapping("/eliminarRelacionGenericoDiagnostico")
    public ResponseEntity<?> eliminarRelacionGenericoDiagnostico(
            @RequestBody Map<String, Object> request
    ) {
        String diacod = request.get("diacod").toString();
        String codgen = request.get("codgen").toString();

        Map<String, Object> result = service.eliminarRelacionGenericoDiagnostico(
                diacod,
                codgen
        );
        return ResponseEntity.ok(result);
    }

    // =========================================
    // GUARDAR GENERICOS DIAGNOSTICO MULTIPLE
    // =========================================
    @PostMapping("/guardarGenericoDiagnosticoMulti")
    public ResponseEntity<?> guardarGenericoDiagnosticoMulti(
            @RequestBody Map<String, Object> request
    ) {

        String diacod = request.get("diacod") != null
                ? request.get("diacod").toString()
                : null;

        String codgenList = request.get("codgenList") != null
                ? request.get("codgenList").toString()
                : null;

        String anotaciones = request.get("anotaciones") != null
                ? request.get("anotaciones").toString()
                : null;

        List<Map<String, Object>> result = service.guardarGenericoDiagnosticoMulti(
                diacod,
                codgenList,
                anotaciones
        );

        return ResponseEntity.ok(result);
    }

    // =========================================
    // ELIMINAR MULTIPLES RELACIONES
    // =========================================
    @PostMapping("/eliminarMultiplesDiagnosticoGenerico")
    public ResponseEntity<?> eliminarMultiplesRelacionesDiagnosticoGenerico(
            @RequestBody Map<String, Object> request
    ) {

        String diacod = request.get("diacod") != null
                ? request.get("diacod").toString()
                : null;

        String codgenList = request.get("codgenList") != null
                ? request.get("codgenList").toString()
                : null;

        List<Map<String, Object>> result =
                service.eliminarMultiplesRelacionesDiagnosticoGenerico(
                        diacod,
                        codgenList
                );

        return ResponseEntity.ok(result);
    }
}
