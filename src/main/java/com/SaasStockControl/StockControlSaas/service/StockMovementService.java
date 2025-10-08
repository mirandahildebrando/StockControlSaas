package com.SaasStockControl.StockControlSaas.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.SaasStockControl.StockControlSaas.model.StockMovement;
import com.SaasStockControl.StockControlSaas.repository.StockMovementRepository;

// Serviço para gerenciar movimentos de estoque
@Service
public class StockMovementService {

    // Injeção do repositório de movimentos de estoque
    private final StockMovementRepository stockMovementRepository;

    public StockMovementService(StockMovementRepository stockMovementRepository) {
        this.stockMovementRepository = stockMovementRepository;
    }

    // Métodos para gerenciar movimentos de estoque 

    // Criar um novo movimento de estoque
    public StockMovement createStockMovement(StockMovement stockMovement) {
        return stockMovementRepository.save(stockMovement);
    }

    // Listar todos os movimentos de estoque
    public List<StockMovement> getAllStockMovements() {
        return stockMovementRepository.findAll();
    }

    // Obter um movimento de estoque por ID
    public StockMovement getStockMovementById(Long id) {
        return stockMovementRepository.findById(id).orElse(null);
    }

    // Atualizar um movimento de estoque existente
    public StockMovement updateStockMovement(Long id, StockMovement stockMovementDetails) {
        StockMovement stockMovement = stockMovementRepository.findById(id).orElse(null);
        if (stockMovement != null) {
            stockMovement.setProduct(stockMovementDetails.getProduct());
            stockMovement.setQuantity(stockMovementDetails.getQuantity());
            stockMovement.setType(stockMovementDetails.getType());
            stockMovement.setDateTime(stockMovementDetails.getDateTime());
            return stockMovementRepository.save(stockMovement);
        }
        return null;
    }

    // Deletar um movimento de estoque
    public boolean deleteStockMovement(Long id) {
        if (stockMovementRepository.existsById(id)) {
            stockMovementRepository.deleteById(id);
            return true;
        } else {
            return false;
        }
    }

}
