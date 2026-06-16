package com.inventory.smart.controller;

import com.inventory.smart.dto.AlertaStockResponse;
import com.inventory.smart.dto.MovimientoRequest;
import com.inventory.smart.dto.MovimientoResponse;
import com.inventory.smart.service.InventarioService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/logistica")
public class LogisticaController {

    private final InventarioService inventarioService;

    public LogisticaController(InventarioService inventarioService) {
        this.inventarioService = inventarioService;
    }

    @PostMapping("/movimientos")
    public ResponseEntity<MovimientoResponse> registrarMovimiento(@Valid @RequestBody MovimientoRequest request) {
        return new ResponseEntity<>(inventarioService.registrarMovimiento(request), HttpStatus.CREATED);
    }

    @GetMapping("/productos/{productoId}/historial")
    public ResponseEntity<List<MovimientoResponse>> obtenerHistorial(@PathVariable Long productoId) {
        return ResponseEntity.ok(inventarioService.obtenerHistorialProducto(productoId));
    }

    @GetMapping("/alertas")
    public ResponseEntity<List<AlertaStockResponse>> verificarAlertas() {
        return ResponseEntity.ok(inventarioService.verificarAlertasStock());
    }
}