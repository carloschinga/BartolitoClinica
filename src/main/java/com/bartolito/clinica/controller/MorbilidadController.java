package com.bartolito.clinica.controller;

import com.bartolito.clinica.service.MorbilidadService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/petitorio/morbilidad")
public class MorbilidadController {

    @Autowired
    private MorbilidadService service;

    // =========================================
    // MORBILIDAD TABLA CIE10
    // =========================================
    @PostMapping("/morbilidadTablaCie10")
    public ResponseEntity<?> listarMorbilidadTablaCie10(
            @RequestBody Map<String, Object> request
    ) {

        String fechaInicio = request.get("fechaInicio") != null
                ? request.get("fechaInicio").toString()
                : null;

        String fechaFin = request.get("fechaFin") != null
                ? request.get("fechaFin").toString()
                : null;

        List<Map<String, Object>> result = service.listarMorbilidadTablaCie10(
                fechaInicio,
                fechaFin
        );

        return ResponseEntity.ok(result);
    }

    // =========================================
    // LISTAR PETITORIO HT
    // =========================================
    @PostMapping("/listarPetitorioHt")
    public ResponseEntity<?> listarPetitorioHt() {

        List<Map<String, Object>> result = service.listarPetitorioHt();

        return ResponseEntity.ok(result);
    }

    // =========================================
    // LISTAR MEDICOS
    // =========================================
    @PostMapping("/listarMedicos")
    public ResponseEntity<?> listarMedicos(
            @RequestBody Map<String, Object> request
    ) {

        String servicios = request.get("servicios") != null
                ? request.get("servicios").toString()
                : null;

        List<Map<String, Object>> result = service.listarMedicos(
                servicios
        );

        return ResponseEntity.ok(result);
    }

    // =========================================
    // LISTAR SERVICIOS
    // =========================================
    @PostMapping("/listarServicios")
    public ResponseEntity<?> listarServicios(
            @RequestBody Map<String, Object> request
    ) {

        String medicos = request.get("medicos") != null
                ? request.get("medicos").toString()
                : null;

        List<Map<String, Object>> result = service.listarServicios(
                medicos
        );

        return ResponseEntity.ok(result);
    }

    // =========================================
    // RANKING MORBILIDAD
    // =========================================
    @PostMapping("/listarRankingMorbilidad")
    public ResponseEntity<?> listarRankingMorbilidad(
            @RequestBody Map<String, Object> request
    ) {

        String fechaInicio = request.get("fechaInicio") != null
                ? request.get("fechaInicio").toString()
                : null;

        String fechaFin = request.get("fechaFin") != null
                ? request.get("fechaFin").toString()
                : null;

        String medicos = request.get("medicos") != null
                ? request.get("medicos").toString()
                : null;

        String servicios = request.get("servicios") != null
                ? request.get("servicios").toString()
                : null;

        List<Map<String, Object>> result = service.listarRankingMorbilidad(
                fechaInicio,
                fechaFin,
                medicos,
                servicios
        );

        return ResponseEntity.ok(result);
    }

    // =========================================
    // GRAFICO GENERICO - LISTAR PRODUCTOS
    // =========================================
    @PostMapping("/listarProductosGenerico")
    public ResponseEntity<?> listarProductosGenerico(
            @RequestBody Map<String, Object> request
    ) {

        String codgen = request.get("codgen") != null
                ? request.get("codgen").toString()
                : null;

        String codalm = request.get("codalm") != null
                ? request.get("codalm").toString()
                : null;

        List<Map<String, Object>> result =
                service.listarProductosGenerico(codgen, codalm);

        return ResponseEntity.ok(result);
    }

    // =========================================
    // GRAFICO GENERICO - LISTAR FARMACIAS
    // =========================================
    @PostMapping("/listarFarmacias")
    public ResponseEntity<?> listarFarmacias() {

        List<Map<String, Object>> result =
                service.listarFarmacias();

        return ResponseEntity.ok(result);
    }

    // =========================================
    // ULTIMAS VENTAS PRODUCTO
    // =========================================
    @PostMapping("/listarUltimasVentasProducto")
    public ResponseEntity<?> listarUltimasVentasProducto(
            @RequestBody Map<String, Object> request
    ) {

        String codpro = request.get("codpro") != null
                ? request.get("codpro").toString()
                : null;

        List<Map<String, Object>> result =
                service.listarUltimasVentasProducto(codpro);

        return ResponseEntity.ok(result);
    }

    // =========================================
    // GRAFICO GENERICO - INFORMACION PRODUCTO
    // =========================================
    @PostMapping("/listarInformacionProducto")
    public ResponseEntity<?> listarInformacionProducto(
            @RequestBody Map<String, Object> request
    ) {

        String prodIds = request.get("prodIds") != null
                ? request.get("prodIds").toString()
                : null;

        String sucurIds = request.get("sucurIds") != null
                ? request.get("sucurIds").toString()
                : null;

        String anio = request.get("anio") != null
                ? request.get("anio").toString()
                : null;

        List<Map<String, Object>> result =
                service.listarInformacionProducto(
                        prodIds,
                        sucurIds,
                        anio
                );

        return ResponseEntity.ok(result);
    }

    // =========================================
    // LISTAR PRODUCTOS NIÑO
    // =========================================
    @PostMapping("/listarProductosNinio")
    public ResponseEntity<?> listarProductosNinio(
            @RequestBody Map<String, Object> request
    ) {

        String codgen = request.get("codgen") != null
                ? request.get("codgen").toString()
                : null;

        List<Map<String, Object>> result =
                service.listarProductosNinio(
                        codgen
                );

        return ResponseEntity.ok(result);
    }

    // =========================================
    // ACTUALIZAR PETITORIO
    // =========================================
    @PostMapping("/actualizarPetitorio")
    public ResponseEntity<?> actualizarPetitorio(
            @RequestBody Map<String, Object> request
    ) {

        String codgen = request.get("codgen") != null
                ? request.get("codgen").toString()
                : null;

        Integer codpro = request.get("codpro") != null
                ? Integer.parseInt(request.get("codpro").toString())
                : null;

        List<Map<String, Object>> result =
                service.actualizarPetitorio(
                        codgen,
                        codpro
                );

        return ResponseEntity.ok(result);
    }

    // =========================================
    // CLÍNICA - PETITORIO - ANÁLISIS DE COBERTURA
    // =========================================
    @PostMapping("/listarAnalisisCobertura")
    public ResponseEntity<?> listarAnalisisCobertura() {

        List<Map<String, Object>> result = service.listarAnalisisCobertura();

        return ResponseEntity.ok(result);
    }
}
