package com.SaasStockControl.StockControlSaas.model;

import java.time.LocalDateTime;

import com.SaasStockControl.StockControlSaas.MovementType;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

// Criando a entidade StockMovement
@Entity
public class StockMovement {

    //Id com auto incremento
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    // Relacionamento ManyToOne com Product e User
    @ManyToOne
    @JoinColumn(name = "product_id")
    private Product product;
    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;
    // Tipo de movimento: entrada ou saída
    @Enumerated(EnumType.STRING)
    private MovementType type;
    // Quantidade movimentada
    private int quantity;
    // Data e hora do movimento
    private LocalDateTime dateTime;

    // Construtores
    public StockMovement() {

    }

    public StockMovement(Product product, User user, MovementType type, int quantity, LocalDateTime dateTime) {
        this.product = product;
        this.user = user;
        this.type = type;
        this.quantity = quantity;
        this.dateTime = dateTime;
    }

     // Getters e Setters

    public Long getId() {
        return id;
    }


    public Product getProduct() {
        return product;
    }

    public void setProduct(Product product) {
        this.product = product;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public MovementType getType() {
        return type;
    }

    public void setType(MovementType type) {
        this.type = type;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public LocalDateTime getDateTime() {
        return dateTime;
    }

    public void setDateTime(LocalDateTime dateTime) {
        this.dateTime = dateTime;
    }

   

    


}
