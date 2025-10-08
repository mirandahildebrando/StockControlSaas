package com.SaasStockControl.StockControlSaas.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.SaasStockControl.StockControlSaas.model.Product;
import com.SaasStockControl.StockControlSaas.repository.ProductRepository;

// Serviço para gerenciar produtos
@Service
public class ProductService {

    // Injeção do repositório de produtos
    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    // Método para criar um novo produto
    public Product createProduct(Product product) {
        return productRepository.save(product);
    }

    // Listar todos os produtos
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    // Obter um produto por ID
    public Product getProductById(Long id) {
        return productRepository.findById(id).orElse(null);
    }

    // Atualizar um produto existente
    public Product updateProduct(Long id, Product productDetails) {
        Product product = productRepository.findById(id).orElse(null);
        if (product != null) {
            product.setName(productDetails.getName());
            product.setDescription(productDetails.getDescription());
            product.setSku(productDetails.getSku());
            product.setBarcode(productDetails.getBarcode());
            product.setCostPrice(productDetails.getCostPrice());
            product.setSalePrice(productDetails.getSalePrice());
            product.setCurrentStock(productDetails.getCurrentStock());
            return productRepository.save(product);
        }
        return null;
    }

    // Deletar um produto
    public boolean deleteProduct(Long id) {
        if (productRepository.existsById(id)) {
            productRepository.deleteById(id);
            return true;
        } else {
            return false;
        }
    }
}
