package com.bartolito.clinica.service;

import com.bartolito.clinica.repository.SolicitudRepository;
import com.bartolito.clinica.util.dto.petitorio.PetitorioSolicitudMovimientoRequest;
import com.bartolito.clinica.util.dto.petitorio.PetitorioSolicitudRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;

@Component
public class SolicitudService {
    @Autowired
    private SolicitudRepository repository;

    // =========================================
    // PETITORIO - OBTENER SOLICITUD
    // =========================================
    public List<Map<String, Object>> obtener(Integer solicitudId) {
        return repository.obtener(solicitudId);
    }

    // =========================================
    // PETITORIO - GUARDAR / ACTUALIZAR SOLICITUD
    // =========================================
    public List<Map<String, Object>> save(PetitorioSolicitudRequest request) {
        return repository.save(request);
    }

    // =========================================
    // PETITORIO - LISTAR SOLICITUDES
    // =========================================
    public List<Map<String, Object>> listar(PetitorioSolicitudRequest request) {
        return repository.listar(request);
    }

    // =========================================
    // LISTAR MOVIMIENTOS
    // =========================================
    public List<Map<String, Object>> listar(PetitorioSolicitudMovimientoRequest request) {
        return repository.listar(request);
    }

    // =========================================
    // GUARDAR / ACTUALIZAR MOVIMIENTO
    // =========================================
    public List<Map<String, Object>> saveOrUpdate(PetitorioSolicitudMovimientoRequest request) {
        return repository.saveOrUpdate(request);
    }
}