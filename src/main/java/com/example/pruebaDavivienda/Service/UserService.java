package com.example.pruebaDavivienda.Service;

import com.example.pruebaDavivienda.Model.User;
import com.example.pruebaDavivienda.Repository.UserRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
@Service
public class UserService implements UserInterface{
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public List<User> getDates() {
        return userRepository.findAll();
    }

    @Override
    public Optional<User> getID(Long ID) {
        return userRepository.findById(ID);
    }

    @Override
    public ResponseEntity<String> saveUser(User saveUser) {
        userRepository.save(saveUser);
        return null;
    }

    @Override
    public void deleteUser(Long id) {
      userRepository.deleteById(id);
    }

    @Override
    public void editUser(Long id, User editUser) {
      User update = userRepository.findById(id).orElse(null);
      if (update !=null){
       update.setName(editUser.getName());
       update.setLastName(editUser.getLastName());
       update.setEmail(editUser.getEmail());
       update.setPassword(editUser.getPassword());
       userRepository.save(update);
      }else {
          System.out.print("No se encontro usuario relacionado con: " + update);
      }

    }
}
