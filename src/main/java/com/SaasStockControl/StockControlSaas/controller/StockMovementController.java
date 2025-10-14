package com.SaasStockControl.StockControlSaas.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.SaasStockControl.StockControlSaas.model.StockMovement;
import com.SaasStockControl.StockControlSaas.service.StockMovementService;

@RestController
@RequestMapping("/stock-movements")
public class StockMovementController {

    private final StockMovementService stockMovementService;

    public StockMovementController(StockMovementService stockMovementService) {
        this.stockMovementService = stockMovementService;
    }

    @PostMapping
    public StockMovement createStockMovement(@RequestBody StockMovement stockMovement) {
        return stockMovementService.createStockMovement(stockMovement);
    }

    @GetMapping
    public List<StockMovement> getAllStockMovements() {
        return stockMovementService.getAllStockMovements();
    }

    @GetMapping("/{id}")
    public StockMovement getStockMovementById(@PathVariable Long id) {
        return stockMovementService.getStockMovementById(id);
    }

    @PutMapping("/{id}")
    public StockMovement updateStockMovement(@PathVariable Long id, @RequestBody StockMovement stockMovement) {
        return stockMovementService.updateStockMovement(id, stockMovement);
    }

    @DeleteMapping("/{id}")
    public boolean deleteStockMovement(@PathVariable Long id) {
        return stockMovementService.deleteStockMovement(id);
    }

   

}
