package com.bartolito.clinica.controller;

import com.bartolito.clinica.service.RecetaService;
import org.json.JSONArray;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/receta")
public class RecetaController {

    @Autowired
    private RecetaService recetaService;

    @PostMapping("/listarmedicos")
    public String listarMedicos() {
        return recetaService.listarMedicos();
    }

    @PostMapping("/listarservicios")
    public String listarServicios() {
        return recetaService.listarServicios();
    }

    @PostMapping("/listarmedicosxespecialidad")
    public String listarMedicosPorServicios(@RequestBody Map<String, List<String>> body) {
        List<String> servicios = body.get("servicios");
        return recetaService.listarMedicosPorServicios(servicios);
    }


    @PostMapping("/listarDiagnosticos")
    public ResponseEntity<Map<String,Object>> listarDiagnosticos(@RequestBody Map<String,Object> payload){
        Map<String,Object> response = new HashMap<>();
        try {
            String paciente = (String) payload.get("paciente");
            List<String> servicios = (List<String>) payload.get("servicios");
            List<String> medicos = (List<String>) payload.get("medicos");
            LocalDate fechaInicio = LocalDate.parse((String) payload.get("fechainicio"));
            LocalDate fechaFin = LocalDate.parse((String) payload.get("fechafin"));

            String data = recetaService.listarDiagnosticos(paciente, servicios, medicos, fechaInicio, fechaFin);

            response.put("resultado", "ok");
            response.put("data", new JSONArray(data)); // DataTables espera un JSONArray
            return ResponseEntity.ok(response);

        } catch(Exception e){
            e.printStackTrace();
            response.put("resultado", "error");
            response.put("mensaje", e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }

}
