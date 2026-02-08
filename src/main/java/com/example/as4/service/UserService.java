package com.example.as4.service;

import com.example.as4.model.dto.UserDTO;

import java.util.List;

public interface UserService {
    UserDTO create(UserDTO dto);
    UserDTO getById(Long id);
    UserDTO update(Long id, UserDTO dto);
    void delete(Long id);
    List<UserDTO> getAll();
    }

