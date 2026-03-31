package com.example.pruebaDavivienda.Controller;

import com.example.pruebaDavivienda.Model.Transactions;
import com.example.pruebaDavivienda.Model.User;
import com.example.pruebaDavivienda.Service.TransactionService;
import com.example.pruebaDavivienda.Service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.CrossOrigin;

import java.util.List;
@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/Transactions")
public class TransactionController {
    @Autowired
    private final TransactionService transactionService;

    public TransactionController(TransactionService transactionService) {
        this.transactionService = transactionService;
    }


    @GetMapping
    public List<Transactions> getDates(){
        return transactionService.getDatesTransaction();
    }
    @GetMapping("/{id}")
    public ResponseEntity<String> getID(@PathVariable("id") Long id){
        transactionService.getIDTransaction(id);
        return ResponseEntity.ok("Se obtuvo el id Correctamente: " + id);
    }

    @PostMapping("/saveTransaction")
    public ResponseEntity<String>saveTransaction(@RequestBody Transactions saveDates){
        transactionService.saveTransaction(saveDates);
        return ResponseEntity.ok("Datos guardados correctamente");
    }
    @DeleteMapping("/deleteTransaction/{id}")
    public ResponseEntity<String> eliminarDatos(@PathVariable Long id){
        transactionService.deleteTransaction(id);
        return ResponseEntity.ok("Datos eliminados correctamente");
    }

    @PutMapping("/updateTransaction/{id}")
    public ResponseEntity<String> actualizarDatos(@PathVariable Long id, @RequestBody Transactions actualizarDatos){
        transactionService.editTransaction(id,actualizarDatos);
        return ResponseEntity.ok("Datos actualizados correctamente");
    }
}
