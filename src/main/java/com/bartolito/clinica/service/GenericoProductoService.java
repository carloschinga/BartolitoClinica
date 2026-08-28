package com.bartolito.clinica.service;

import com.bartolito.clinica.repository.GenericoProductoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class GenericoProductoService {

    @Autowired
    private GenericoProductoRepository repository;

    // =========================================
    // GENÉRICOS
    // =========================================
    public List<Map<String, Object>> listarGenericos(
            String palabraClave
    ) {
        return repository.listarGenericos(palabraClave);
    }

    // =========================================
    // PRODUCTOS POR GENÉRICO
    // =========================================
    public List<Map<String, Object>> listarProductosPorGenerico(
            String codgen,
            String palabraClave
    ) {
        return repository.listarProductosPorGenerico(codgen, palabraClave);
    }

    // =========================================
    // OBTENER DATOS PRODUCTO
    // =========================================
    public List<Map<String, Object>> obtenerProductoPorCodpro(
            String codpro
    ) {
        return repository.obtenerProductoPorCodpro(codpro);
    }

    // =========================================
    // PRODUCTOS DISPONIBLES PARA GENÉRICO
    // =========================================
    public List<Map<String, Object>> listarProductosDisponiblesParaGenerico(
            String codgen,
            String palabraClave
    ) {
        return repository.listarProductosDisponiblesParaGenerico(codgen, palabraClave);
    }

    // =========================================
    // PRODUCTOS RELACIONADOS CON GENÉRICO
    // =========================================
    public List<Map<String, Object>> listarProductosRelacionadosConGenerico(
            String codgen,
            String palabraClave
    ) {
        return repository.listarProductosRelacionadosConGenerico(codgen, palabraClave);
    }

    // =========================================
    // GUARDAR PRODUCTOS A GENÉRICO
    // =========================================
    public Map<String, Object> guardarProductosGenerico(
            String codgen,
            String codproList,
            String anotaciones,
            String usenam,
            String hostname
    ) {
        return repository.guardarProductosGenerico(
                codgen,
                codproList,
                anotaciones,
                usenam,
                hostname
        );
    }

    // =========================================
    // ELIMINAR PRODUCTO DE GENÉRICO
    // =========================================
    public Map<String, Object> eliminarProductoGenerico(
            String codgen,
            String codpro
    ) {
        return repository.eliminarProductoGenerico(codgen, codpro);
    }

    // =========================================
    // ELIMINAR MÚLTIPLES PRODUCTOS DE GENÉRICO
    // =========================================
    public Map<String, Object> eliminarMultiplesProductosGenerico(
            String codgen,
            String codproList
    ) {
        return repository.eliminarMultiplesProductosGenerico(codgen, codproList);
    }

}
