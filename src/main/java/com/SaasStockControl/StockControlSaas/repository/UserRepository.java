package com.SaasStockControl.StockControlSaas.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.SaasStockControl.StockControlSaas.model.User;

// Criando o repositório para a entidade User
@Repository
public interface UserRepository extends JpaRepository<User, Long> {


} 


