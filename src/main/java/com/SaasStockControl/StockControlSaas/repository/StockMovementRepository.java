package com.SaasStockControl.StockControlSaas.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.SaasStockControl.StockControlSaas.model.StockMovement;

// Criando o repositório para a entidade StockMovement
@Repository
public interface StockMovementRepository extends JpaRepository<StockMovement, Long> {

}
