package com.bartolito.clinica.repository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;

@Repository
public class GenericoProductoRepository {

    @Autowired
    @Qualifier("lolfarJdbcTemplate")
    private JdbcTemplate jdbcTemplate;

    // =========================================
    // GENÉRICOS
    // =========================================
    public List<Map<String, Object>> listarGenericos(
            String palabraClave
    ) {
        String sql = "EXEC sp_bart_clinica_petitorio_listar_genericos ?";
        return jdbcTemplate.queryForList(sql, palabraClave);
    }

    // =========================================
    // PRODUCTOS POR GENÉRICO
    // =========================================
    public List<Map<String, Object>> listarProductosPorGenerico(
            String codgen,
            String palabraClave
    ) {
        String sql = "EXEC sp_bart_clinica_petitorio_listar_productos_por_generico ?, ?";
        return jdbcTemplate.queryForList(sql, codgen, palabraClave);
    }

    // =========================================
    // OBTENER DATOS PRODUCTO
    // =========================================
    public List<Map<String, Object>> obtenerProductoPorCodpro(
            String codpro
    ) {
        String sql = "EXEC sp_bart_clinica_obtener_producto_por_codpro ?";
        return jdbcTemplate.queryForList(sql, codpro);
    }

    // =========================================
    // PRODUCTOS DISPONIBLES PARA GENÉRICO
    // =========================================
    public List<Map<String, Object>> listarProductosDisponiblesParaGenerico(
            String codgen,
            String palabraClave
    ) {
        String sql = "EXEC sp_bart_clinica_petitorio_listar_productos_disponibles_para_generico ?, ?";
        return jdbcTemplate.queryForList(sql, codgen, palabraClave);
    }

    // =========================================
    // PRODUCTOS RELACIONADOS CON GENÉRICO
    // =========================================
    public List<Map<String, Object>> listarProductosRelacionadosConGenerico(
            String codgen,
            String palabraClave
    ) {
        String sql = "EXEC sp_bart_clinica_petitorio_listar_productos_relacionados_con_generico ?, ?";
        return jdbcTemplate.queryForList(sql, codgen, palabraClave);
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
        String sql = "EXEC sp_bart_clinica_petitorio_guardar_productos_generico ?, ?, ?, ?, ?";
        return jdbcTemplate.queryForMap(sql, codgen, codproList, anotaciones, usenam, hostname);
    }

    // =========================================
    // ELIMINAR PRODUCTO DE GENÉRICO
    // =========================================
    public Map<String, Object> eliminarProductoGenerico(
            String codgen,
            String codpro
    ) {
        String sql = "EXEC sp_bart_clinica_petitorio_eliminar_producto_generico ?, ?";
        return jdbcTemplate.queryForMap(sql, codgen, codpro);
    }

    // =========================================
    // ELIMINAR MÚLTIPLES PRODUCTOS DE GENÉRICO
    // =========================================
    public Map<String, Object> eliminarMultiplesProductosGenerico(
            String codgen,
            String codproList
    ) {
        String sql = "EXEC sp_bart_clinica_petitorio_eliminar_multiples_productos_generico ?, ?";
        return jdbcTemplate.queryForMap(sql, codgen, codproList);
    }
}
