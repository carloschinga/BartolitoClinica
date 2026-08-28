package com.bartolito.clinica.controller;


import com.bartolito.clinica.service.DiagnosticoGenericoService;
import com.bartolito.clinica.service.GenericoProductoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/petitorio/generico")
public class GenericoProductoController {

    @Autowired
    private GenericoProductoService service;

    // =========================================
    // GENÉRICOS
    // =========================================
    @PostMapping("/listarGenericos")
    public ResponseEntity<?> listarGenericos(
            @RequestBody Map<String, Object> request
    ) {
        String palabraClave = request.get("palabraClave") != null
                ? request.get("palabraClave").toString()
                : null;

        List<Map<String, Object>> result = service.listarGenericos(palabraClave);
        return ResponseEntity.ok(result);
    }

    // =========================================
    // PRODUCTOS POR GENÉRICO
    // =========================================
    @PostMapping("/listarProductosPorGenerico")
    public ResponseEntity<?> listarProductosPorGenerico(
            @RequestBody Map<String, Object> request
    ) {
        String codgen = request.get("codgen") != null
                ? request.get("codgen").toString()
                : null;

        String palabraClave = request.get("palabraClave") != null
                ? request.get("palabraClave").toString()
                : null;

        List<Map<String, Object>> result = service.listarProductosPorGenerico(
                codgen,
                palabraClave
        );
        return ResponseEntity.ok(result);
    }

    // =========================================
    // PRODUCTOS DISPONIBLES PARA GENÉRICO
    // =========================================
    @PostMapping("/listarProductosDisponiblesParaGenerico")
    public ResponseEntity<?> listarProductosDisponiblesParaGenerico(
            @RequestBody Map<String, Object> request
    ) {
        String codgen = request.get("codgen").toString();
        String palabraClave = request.get("palabraClave") != null
                ? request.get("palabraClave").toString()
                : null;

        List<Map<String, Object>> result = service.listarProductosDisponiblesParaGenerico(
                codgen,
                palabraClave
        );
        return ResponseEntity.ok(result);
    }

    // =========================================
    // PRODUCTOS RELACIONADOS CON GENÉRICO
    // =========================================
    @PostMapping("/listarProductosRelacionadosConGenerico")
    public ResponseEntity<?> listarProductosRelacionadosConGenerico(
            @RequestBody Map<String, Object> request
    ) {
        String codgen = request.get("codgen").toString();
        String palabraClave = request.get("palabraClave") != null
                ? request.get("palabraClave").toString()
                : null;

        List<Map<String, Object>> result = service.listarProductosRelacionadosConGenerico(
                codgen,
                palabraClave
        );
        return ResponseEntity.ok(result);
    }

    // =========================================
    // OBTENER DATOS PRODUCTO
    // =========================================
    @PostMapping("/obtenerProductoPorCodpro")
    public ResponseEntity<?> obtenerProductoPorCodpro(
            @RequestBody Map<String, Object> request
    ) {
        String codpro = request.get("codpro").toString();

        List<Map<String, Object>> result = service.obtenerProductoPorCodpro(
                codpro
        );
        return ResponseEntity.ok(result);
    }

    // =========================================
    // GUARDAR PRODUCTOS A GENÉRICO
    // =========================================
    @PostMapping("/guardarProductosGenerico")
    public ResponseEntity<?> guardarProductosGenerico(
            @RequestBody Map<String, Object> request
    ) {
        String codgen = request.get("codgen").toString();
        String codproList = request.get("codproList").toString();
        String anotaciones = request.get("anotaciones") != null
                ? request.get("anotaciones").toString()
                : null;
        String usenam = request.get("usenam") != null
                ? request.get("usenam").toString()
                : null;
        String hostname = request.get("hostname") != null
                ? request.get("hostname").toString()
                : null;

        Map<String, Object> result = service.guardarProductosGenerico(
                codgen,
                codproList,
                anotaciones,
                usenam,
                hostname
        );
        return ResponseEntity.ok(result);
    }

    // =========================================
    // ELIMINAR PRODUCTO DE GENÉRICO
    // =========================================
    @PostMapping("/eliminarProductoGenerico")
    public ResponseEntity<?> eliminarProductoGenerico(
            @RequestBody Map<String, Object> request
    ) {
        String codgen = request.get("codgen").toString();
        String codpro = request.get("codpro").toString();

        Map<String, Object> result = service.eliminarProductoGenerico(codgen, codpro);
        return ResponseEntity.ok(result);
    }

    // =========================================
    // ELIMINAR MÚLTIPLES PRODUCTOS DE GENÉRICO
    // =========================================
    @PostMapping("/eliminarMultiplesProductosGenerico")
    public ResponseEntity<?> eliminarMultiplesProductosGenerico(
            @RequestBody Map<String, Object> request
    ) {
        String codgen = request.get("codgen").toString();
        String codproList = request.get("codproList").toString();

        Map<String, Object> result = service.eliminarMultiplesProductosGenerico(
                codgen,
                codproList
        );
        return ResponseEntity.ok(result);
    }
}
