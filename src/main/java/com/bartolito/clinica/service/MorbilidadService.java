package com.bartolito.clinica.service;


import com.bartolito.clinica.repository.MorbilidadRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class MorbilidadService {

    @Autowired
    private MorbilidadRepository repository;

    // =========================================
    // MORBILIDAD TABLA CIE10
    // =========================================
    public List<Map<String, Object>> listarMorbilidadTablaCie10(
            String fechaInicio,
            String fechaFin
    ) {

        return repository.listarMorbilidadTablaCie10(
                fechaInicio,
                fechaFin
        );
    }

    // =========================================
    // LISTAR PETITORIO HT
    // =========================================
    public List<Map<String, Object>> listarPetitorioHt() {

        return repository.listarPetitorioHt();
    }

    // =========================================
    // LISTAR MEDICOS
    // =========================================
    public List<Map<String, Object>> listarMedicos(
            String servicios
    ) {

        return repository.listarMedicos(
                servicios
        );
    }

    // =========================================
    // LISTAR SERVICIOS
    // =========================================
    public List<Map<String, Object>> listarServicios(
            String medicos
    ) {

        return repository.listarServicios(
                medicos
        );
    }

    // =========================================
    // RANKING MORBILIDAD
    // =========================================
    public List<Map<String, Object>> listarRankingMorbilidad(
            String fechaInicio,
            String fechaFin,
            String medicos,
            String servicios
    ) {

        return repository.listarRankingMorbilidad(
                fechaInicio,
                fechaFin,
                medicos,
                servicios
        );
    }

    // =========================================
    // GRAFICO GENERICO - LISTAR PRODUCTOS
    // =========================================
    public List<Map<String, Object>> listarProductosGenerico(
            String codgen,
            String codalm
    ) {

        return repository.listarProductosGenerico(
                codgen, codalm
        );
    }

    // =========================================
    // GRAFICO GENERICO - LISTAR FARMACIAS
    // =========================================
    public List<Map<String, Object>> listarFarmacias() {

        return repository.listarFarmacias();
    }

    // =========================================
    // ULTIMAS VENTAS PRODUCTO
    // =========================================
    public List<Map<String, Object>> listarUltimasVentasProducto(
            String codpro
    ) {

        return repository.listarUltimasVentasProducto(
                codpro
        );
    }

    // =========================================
    // GRAFICO GENERICO - INFORMACION PRODUCTO
    // =========================================
    public List<Map<String, Object>> listarInformacionProducto(
            String prodIds,
            String sucurIds,
            String anio
    ) {

        return repository.listarInformacionProducto(
                prodIds,
                sucurIds,
                anio
        );
    }

    // =========================================
    // GRAFICO GENERICO - LISTAR PRODUCTOS NIÑO
    // =========================================
    public List<Map<String, Object>> listarProductosNinio(
            String codgen
    ) {

        return repository.listarProductosNinio(
                codgen
        );
    }

    // =========================================
    // GRAFICO GENERICO - ACTUALIZAR PETITORIO
    // =========================================
    public List<Map<String, Object>> actualizarPetitorio(
            String codgen,
            Integer codpro
    ) {

        return repository.actualizarPetitorio(
                codgen,
                codpro
        );
    }

    // =========================================
    // CLÍNICA - PETITORIO - ANÁLISIS DE COBERTURA
    // =========================================
    public List<Map<String, Object>> listarAnalisisCobertura() {

        return repository.listarAnalisisCobertura();
    }
}
