package com.bartolito.clinica.repository;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;

@Repository
public class DiagnosticoGenericoRepository {

    @Autowired
    @Qualifier("lolfarJdbcTemplate")
    private JdbcTemplate jdbcTemplate;

    // =========================================
    // DIAGNÓSTICOS
    // =========================================
    public List<Map<String, Object>> listarDiagnosticos(
            String palabraClave
    ) {
        String sql = "EXEC sp_bart_clinica_petitorio_listar_diagnosticos ?";
        return jdbcTemplate.queryForList(sql, palabraClave);
    }

    // =========================================
    // GENÉRICOS POR DIAGNÓSTICO
    // =========================================
    public List<Map<String, Object>> listarGenericosPorDiagnostico(
            String palabraClave,
            String diacod
    ) {
        String sql = "EXEC sp_bart_clinica_petitorio_listar_genericos_por_diagnostico ?, ?";
        return jdbcTemplate.queryForList(sql, palabraClave, diacod);
    }

    // =========================================
    // GENÉRICOS RELACIONADOS A DIAGNÓSTICO
    // =========================================
    public List<Map<String, Object>> listarGenericosDiagnostico(
            String diacod
    ) {
        String sql = "EXEC sp_bart_clinica_petitorio_listar_genericos_diagnostico ?";
        return jdbcTemplate.queryForList(sql, diacod);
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
        String sql = "EXEC sp_bart_clinica_petitorio_guardar_relacion_generico_diagnostico ?, ?, ?, ?";
        return jdbcTemplate.queryForMap(sql, diacod, codgen, original, anotaciones);
    }

    // =========================================
    // ELIMINAR RELACIÓN GENÉRICO-DIAGNÓSTICO
    // =========================================
    public Map<String, Object> eliminarRelacionGenericoDiagnostico(
            String diacod,
            String codgen
    ) {
        String sql = "EXEC sp_bart_clinica_petitorio_eliminar_relacion_generico_diagnostico ?, ?";
        return jdbcTemplate.queryForMap(sql, diacod, codgen);
    }

    // =========================================
    // GUARDAR GENERICOS DIAGNOSTICO MULTIPLE
    // =========================================
    public List<Map<String, Object>> guardarGenericoDiagnosticoMulti(
            String diacod,
            String codgenList,
            String anotaciones
    ) {

        String sql = "EXEC sp_bart_clinica_petitorio_guardar_generico_diagnostico_multi ?, ?, ?";

        return jdbcTemplate.queryForList(
                sql,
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

        String sql = "EXEC sp_bart_clinica_petitorio_eliminar_multiples_relaciones_diagnostico_generico ?, ?";

        return jdbcTemplate.queryForList(
                sql,
                diacod,
                codgenList
        );
    }
}
