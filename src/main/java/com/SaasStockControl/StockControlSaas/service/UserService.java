package com.SaasStockControl.StockControlSaas.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.SaasStockControl.StockControlSaas.model.User;
import com.SaasStockControl.StockControlSaas.repository.UserRepository;

import jakarta.persistence.Id;

// Criando o serviço para a entidade User
@Service
public class UserService {

    // Injetando o repositório de User
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    // Métodos de serviço para User CRUD

    // Criar um novo usuário
    public User createUser(User user) {
        return userRepository.save(user);
    }

    // Listar todos os usuários
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    // Obter um usuário por ID
    public User getUserById(Long id) {
        return userRepository.findById(id).orElse(null);
    }

    // Atualizar um usuário existente
    public User updateUser(Long id, User userDetails) {
        User user = userRepository.findById(id).orElse(null);
        if (user != null) {
            user.setUsername(userDetails.getUsername());
            user.setEmail(userDetails.getEmail());
            user.setPassword(userDetails.getPassword());
            user.setRole(userDetails.getRole());
            return userRepository.save(user);
        }
        return null;
    }

    // Deletar um usuário
    public boolean deleteUser(Long id) {
        if (userRepository.existsById(id)) {
            userRepository.deleteById(id);
            return true;
        } else {
            return false;
        }
    }
}
