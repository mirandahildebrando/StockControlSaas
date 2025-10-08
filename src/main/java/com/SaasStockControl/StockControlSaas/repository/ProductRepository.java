package com.SaasStockControl.StockControlSaas.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.SaasStockControl.StockControlSaas.model.Product;

// Criando o repositório para a entidade Product
@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

}
