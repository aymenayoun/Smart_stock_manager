package com.triplea.InventoryManagementSystem.service;

import com.triplea.InventoryManagementSystem.dto.LoginRequest;
import com.triplea.InventoryManagementSystem.dto.RegisterRequest;
import com.triplea.InventoryManagementSystem.dto.Response;
import com.triplea.InventoryManagementSystem.dto.UserDTO;
import com.triplea.InventoryManagementSystem.entity.User;

public interface UserService {
    Response registerUser(RegisterRequest registerRequest);
    Response loginUser(LoginRequest loginRequest);
    Response getAllUsers();
    User getCurrentLoggedInUser();
    Response updateUser(Long id, UserDTO userDTO);
    Response deleteUser(Long id);
    Response getUserTransactions(Long id);
    Response getNonAdminUsers();
}
