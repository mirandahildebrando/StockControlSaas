package com.SaasStockControl.StockControlSaas.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.SaasStockControl.StockControlSaas.model.StockMovement;
import com.SaasStockControl.StockControlSaas.model.Product;
import com.SaasStockControl.StockControlSaas.model.User;
import com.SaasStockControl.StockControlSaas.repository.StockMovementRepository;
import com.SaasStockControl.StockControlSaas.repository.ProductRepository;
import com.SaasStockControl.StockControlSaas.repository.UserRepository;

@Service
public class StockMovementService {

    private final StockMovementRepository stockMovementRepository;
    private final ProductRepository productRepository;
    private final UserRepository userRepository;

    public StockMovementService(StockMovementRepository stockMovementRepository,
                                ProductRepository productRepository,
                                UserRepository userRepository) {
        this.stockMovementRepository = stockMovementRepository;
        this.productRepository = productRepository;
        this.userRepository = userRepository;
    }

    public StockMovement createStockMovement(StockMovement stockMovement) {
        Product product = productRepository.findById(stockMovement.getProduct().getId())
                .orElseThrow(() -> new ResourceNotFoundException("Product not found with id " + stockMovement.getProduct().getId()));

        User user = userRepository.findById(stockMovement.getUser().getId())
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id " + stockMovement.getUser().getId()));

        stockMovement.setProduct(product);
        stockMovement.setUser(user);

        return stockMovementRepository.save(stockMovement);
    }

    public List<StockMovement> getAllStockMovements() {
        return stockMovementRepository.findAll();
    }

    public StockMovement getStockMovementById(Long id) {
        return stockMovementRepository.findById(id).orElse(null);
    }

    public StockMovement updateStockMovement(Long id, StockMovement stockMovementDetails) {
        StockMovement stockMovement = stockMovementRepository.findById(id).orElse(null);
        if (stockMovement != null) {
            Product product = productRepository.findById(stockMovementDetails.getProduct().getId())
                    .orElseThrow(() -> new ResourceNotFoundException("Product not found with id " + stockMovementDetails.getProduct().getId()));

            User user = userRepository.findById(stockMovementDetails.getUser().getId())
                    .orElseThrow(() -> new ResourceNotFoundException("User not found with id " + stockMovementDetails.getUser().getId()));

            stockMovement.setProduct(product);
            stockMovement.setUser(user);
            stockMovement.setQuantity(stockMovementDetails.getQuantity());
            stockMovement.setType(stockMovementDetails.getType());
            stockMovement.setDateTime(stockMovementDetails.getDateTime());
            return stockMovementRepository.save(stockMovement);
        }
        return null;
    }

    public boolean deleteStockMovement(Long id) {
        if (stockMovementRepository.existsById(id)) {
            stockMovementRepository.deleteById(id);
            return true;
        } else {
            return false;
        }
    }

    // Exception para recurso não encontrado
    public static class ResourceNotFoundException extends RuntimeException {
        public ResourceNotFoundException(String message) {
            super(message);
        }
    }
}
