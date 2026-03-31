package com.example.pruebaDavivienda.Service;

import com.example.pruebaDavivienda.Model.Transactions;
import com.example.pruebaDavivienda.Model.User;
import org.springframework.http.ResponseEntity;

import java.util.List;
import java.util.Optional;

public interface TransactionsInterface {
    List<Transactions> getDatesTransaction();
    Optional<Transactions> getIDTransaction(Long ID);
    ResponseEntity<String> saveTransaction(Transactions saveTransaction);
    void deleteTransaction(Long id);
    void editTransaction(Long id, Transactions editTransaction);
}
