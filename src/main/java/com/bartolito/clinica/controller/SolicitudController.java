package com.bartolito.clinica.controller;

import com.bartolito.clinica.service.SolicitudService;
import com.bartolito.clinica.util.dto.petitorio.PetitorioSolicitudMovimientoRequest;
import com.bartolito.clinica.util.dto.petitorio.PetitorioSolicitudRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/solicitud")
public class SolicitudController {

    @Autowired
    private SolicitudService service;

    // =========================================
    // PETITORIO - OBTENER SOLICITUD
    // =========================================
    @PostMapping("/get")
    public ResponseEntity<?> obtener(@RequestBody Map<String, Object> params) {

        Integer solicitudId = Integer.valueOf(
                params.get("solicitud_id").toString()
        );

        return ResponseEntity.ok(service.obtener(solicitudId));
    }

    // =========================================
    // PETITORIO - GUARDAR / ACTUALIZAR SOLICITUD
    // =========================================
    @PostMapping("/save")
    public ResponseEntity<?> save(@RequestBody PetitorioSolicitudRequest request) {

        return ResponseEntity.ok(service.save(request));
    }

    // =========================================
    // PETITORIO - LISTAR SOLICITUDES
    // =========================================
    @PostMapping("/listar")
    public ResponseEntity<?> listar(@RequestBody PetitorioSolicitudRequest request) {

        return ResponseEntity.ok(service.listar(request));
    }

    // =========================================
    // LISTAR MOVIMIENTOS
    // =========================================
    @PostMapping("/movimientos/listar")
    public ResponseEntity<?> listar(
            @RequestBody PetitorioSolicitudMovimientoRequest request) {

        return ResponseEntity.ok(service.listar(request));
    }

    // =========================================
    // GUARDAR / ACTUALIZAR MOVIMIENTO
    // =========================================
    @PostMapping("/movimientos/save-or-update")
    public ResponseEntity<List<Map<String, Object>>> saveOrUpdate(
            @RequestBody PetitorioSolicitudMovimientoRequest request) {

        return ResponseEntity.ok(service.saveOrUpdate(request));
    }
}