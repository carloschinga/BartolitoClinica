package com.bartolito.clinica.repository;

import com.bartolito.clinica.util.dto.petitorio.PetitorioSolicitudMovimientoRequest;
import com.bartolito.clinica.util.dto.petitorio.PetitorioSolicitudRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;

@Repository
public class SolicitudRepository {

    @Autowired
    @Qualifier("lolfarJdbcTemplate")
    private JdbcTemplate jdbcTemplate;

    // =========================================
    // PETITORIO - OBTENER SOLICITUD
    // =========================================
    public List<Map<String, Object>> obtener(Integer solicitudId) {

        String sql = "EXEC sp_bart_petitorio_solicitud_obtener ?";

        return jdbcTemplate.queryForList(sql, solicitudId);
    }

    // =========================================
    // PETITORIO - GUARDAR / ACTUALIZAR SOLICITUD
    // =========================================
    public List<Map<String, Object>> save(PetitorioSolicitudRequest request) {

        String sql = "EXEC sp_bart_petitorio_solicitud_save ?, ?, ?, ?, ?, ?, ?, ?";

        return jdbcTemplate.queryForList(
                sql,
                request.getSolicitud_id(),
                request.getCodpro(),
                request.getFecha(),
                request.getCantidad(),
                request.getAlmacen(),
                request.getProveedor(),
                request.getUsuario(),
                request.getEstado() != null ? request.getEstado() : true
        );
    }

    // =========================================
    // PETITORIO - LISTAR SOLICITUDES
    // =========================================
    public List<Map<String, Object>> listar(PetitorioSolicitudRequest request) {

        String sql = "EXEC sp_bart_petitorio_solicitud_listar ?, ?, ?, ?, ?, ?";

        return jdbcTemplate.queryForList(
                sql,
                request.getCodpro(),
                request.getFechaInicio(),
                request.getFechaFin(),
                request.getAlmacen(),
                request.getProveedor(),
                request.getEstado()
        );
    }

    // =========================================
    // LISTAR MOVIMIENTOS
    // =========================================
    public List<Map<String, Object>> listar(PetitorioSolicitudMovimientoRequest request) {

        String sql = "EXEC sp_bart_petitorio_solicitud_movimiento_listar ?, ?, ?, ?, ?";

        return jdbcTemplate.queryForList(
                sql,
                request.getCodpro(),
                request.getProceso_id(),
                request.getSolicitud_id(),
                request.getCodalm_origen(),
                request.getEstado()
        );
    }

    // =========================================
    // GUARDAR / ACTUALIZAR MOVIMIENTO
    // =========================================
    public List<Map<String, Object>> saveOrUpdate(PetitorioSolicitudMovimientoRequest request) {

        String sql = "EXEC sp_bart_petitorio_solicitud_movimiento_saveOrUpdate ?, ?, ?, ?, ?, ?, ?, ?, ?, ?";

        return jdbcTemplate.queryForList(
                sql,
                request.getMovimiento_id(),
                request.getProceso_id(),
                request.getSolicitud_id(),
                request.getCodpro(),
                request.getCodalm_origen(),
                request.getCodalm_destino(),
                request.getCantidad(),
                request.getFecha(),
                request.getUsuario(),
                request.getEstado() != null ? request.getEstado() : true
        );
    }
}
