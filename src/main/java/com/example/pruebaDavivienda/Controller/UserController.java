package com.example.pruebaDavivienda.Controller;

import com.example.pruebaDavivienda.Model.User;
import com.example.pruebaDavivienda.Service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user")
public class UserController {
    private final UserService userService;
    @Autowired
    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping
    public List<User> getDates(){
        return userService.getDates();
    }
    @GetMapping("/{id}")
    public ResponseEntity<String> getID(@PathVariable("id") Long id){
        userService.getID(id);
        return ResponseEntity.ok("Se obtuvo el id Correctamente: " + id);
    }

    @PostMapping("/saveUser")
    public ResponseEntity<String>saveUser(@RequestBody User saveDates){
        userService.saveUser(saveDates);
        return ResponseEntity.ok("Datos guardados correctamente");
    }
    @DeleteMapping("/deleteUser/{id}")
    public ResponseEntity<String> eliminarDatos(@PathVariable Long id){
        userService.deleteUser(id);
        return ResponseEntity.ok("Datos eliminados correctamente");
    }

    @PutMapping("/updateUser/{id}")
    public ResponseEntity<String> actualizarDatos(@PathVariable Long id, @RequestBody User actualizarDatos){
        userService.editUser(id,actualizarDatos);
        return ResponseEntity.ok("Datos actualizados correctamente");
    }

}
