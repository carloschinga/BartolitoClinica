package com.bartolito.clinica.repository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;

@Repository
public class MorbilidadRepository {

    @Autowired
    @Qualifier("biJdbcTemplate")
    private JdbcTemplate biJdbcTemplate;

    @Autowired
    @Qualifier("lolfarJdbcTemplate")
    private JdbcTemplate jdbcTemplate;

    // =========================================
    // MORBILIDAD TABLA CIE10
    // =========================================
    public List<Map<String, Object>> listarMorbilidadTablaCie10(
            String fechaInicio,
            String fechaFin
    ) {

        String sql = "EXEC sp_bart_clinica_listar_morbilidad_tabla_cie10 ?, ?";

        return biJdbcTemplate.queryForList(
                sql,
                fechaInicio,
                fechaFin
        );
    }

    // =========================================
    // LISTAR PETITORIO HT
    // =========================================
    public List<Map<String, Object>> listarPetitorioHt() {

        String sql = "EXEC sp_bart_clinica_listar_petitorio_ht";

        return jdbcTemplate.queryForList(sql);
    }

    // =========================================
    // LISTAR MEDICOS
    // =========================================
    public List<Map<String, Object>> listarMedicos(
            String servicios
    ) {

        String sql = "EXEC sp_bart_clinica_listar_medicos ?";

        return biJdbcTemplate.queryForList(
                sql,
                servicios
        );
    }

    // =========================================
    // LISTAR SERVICIOS
    // =========================================
    public List<Map<String, Object>> listarServicios(
            String medicos
    ) {

        String sql = "EXEC sp_bart_clinica_listar_servicios ?";

        return biJdbcTemplate.queryForList(
                sql,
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

        String sql = "EXEC sp_bart_clinica_listar_ranking_morbilidad ?, ?, ?, ?";

        return biJdbcTemplate.queryForList(
                sql,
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

        String sql = "EXEC sp_bart_clinica_grafico_generico_listar_productos ?,?";

        return jdbcTemplate.queryForList(
                sql,
                codgen, codalm
        );
    }

    // =========================================
    // GRAFICO GENERICO - LISTAR FARMACIAS
    // =========================================
    public List<Map<String, Object>> listarFarmacias() {

        String sql = "EXEC sp_bart_clinica_grafico_generico_listar_farmacias";

        return jdbcTemplate.queryForList(sql);
    }

    // =========================================
    // ULTIMAS VENTAS PRODUCTO
    // =========================================
    public List<Map<String, Object>> listarUltimasVentasProducto(
            String codpro
    ) {

        String sql = "EXEC SEL_CONSULTA_ULTIMAS_VENTAS_PRODUCTO ?";

        return jdbcTemplate.queryForList(
                sql,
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

        String sql = "EXEC sp_bart_clinica_grafico_generico_listar_informacion_producto ?, ?, ?";

        return biJdbcTemplate.queryForList(
                sql,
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

        String sql = "EXEC sp_bart_clinica_grafico_generico_listar_productos_ninio ?";

        return jdbcTemplate.queryForList(
                sql,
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

        String sql = "EXEC sp_bart_clinica_grafico_generico_actualizar_petitorio ?, ?";

        return jdbcTemplate.queryForList(
                sql,
                codgen,
                codpro
        );
    }

    // =========================================
    // CLÍNICA - PETITORIO - ANÁLISIS DE COBERTURA
    // =========================================
    public List<Map<String, Object>> listarAnalisisCobertura() {

        String sql = "EXEC sp_bart_clinica_petitorio_listar_analisis_cobertura";

        return jdbcTemplate.queryForList(sql);
    }

}
