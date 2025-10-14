package com.SaasStockControl.StockControlSaas.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.SaasStockControl.StockControlSaas.model.StockMovement;
import com.SaasStockControl.StockControlSaas.service.StockMovementService;
import com.SaasStockControl.StockControlSaas.service.StockMovementService.ResourceNotFoundException;

@RestController
@RequestMapping("/stock-movements")
public class StockMovementController {

    private final StockMovementService stockMovementService;

    public StockMovementController(StockMovementService stockMovementService) {
        this.stockMovementService = stockMovementService;
    }

    @PostMapping
    public ResponseEntity<?> createStockMovement(@RequestBody StockMovement stockMovement) {
        try {
            StockMovement created = stockMovementService.createStockMovement(stockMovement);
            return new ResponseEntity<>(created, HttpStatus.CREATED);
        } catch (ResourceNotFoundException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
        }
    }

    @GetMapping
    public List<StockMovement> getAll() {
        return stockMovementService.getAllStockMovements();
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable Long id) {
        StockMovement stockMovement = stockMovementService.getStockMovementById(id);
        if (stockMovement == null) {
            return new ResponseEntity<>("StockMovement not found", HttpStatus.NOT_FOUND);
        }
        return ResponseEntity.ok(stockMovement);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody StockMovement stockMovement) {
        try {
            StockMovement updated = stockMovementService.updateStockMovement(id, stockMovement);
            if (updated == null) {
                return new ResponseEntity<>("StockMovement not found", HttpStatus.NOT_FOUND);
            }
            return ResponseEntity.ok(updated);
        } catch (ResourceNotFoundException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        boolean deleted = stockMovementService.deleteStockMovement(id);
        if (deleted) {
            return ResponseEntity.noContent().build();
        }
        return new ResponseEntity<>("StockMovement not found", HttpStatus.NOT_FOUND);
    }
}
