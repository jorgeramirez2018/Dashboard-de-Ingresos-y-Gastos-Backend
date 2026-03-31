package com.example.pruebaDavivienda.Service;

import com.example.pruebaDavivienda.Model.User;
import org.springframework.http.ResponseEntity;

import java.util.List;
import java.util.Optional;

public interface UserInterface {
    List<User> getDates();
    Optional<User> getID(Long ID);
    ResponseEntity<String> saveUser(User saveUser);
    void deleteUser(Long id);
    void editUser(Long id, User editUser);

}
