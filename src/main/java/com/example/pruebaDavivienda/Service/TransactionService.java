package com.example.pruebaDavivienda.Service;

import com.example.pruebaDavivienda.Model.Transactions;
import com.example.pruebaDavivienda.Model.User;
import com.example.pruebaDavivienda.Repository.UserRepository;
import com.example.pruebaDavivienda.Repository.UserTransactions;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
@Service
public class TransactionService implements TransactionsInterface {
    private final UserTransactions userTransactions;

    public TransactionService(UserTransactions userTransactions) {
        this.userTransactions = userTransactions;
    }


    @Override
    public List<Transactions> getDatesTransaction() {
        return userTransactions.findAll();
    }

    @Override
    public Optional<Transactions> getIDTransaction(Long ID) {
        return userTransactions.findById(ID);
    }

    @Override
    public ResponseEntity<String> saveTransaction(Transactions saveTransaction) {
        // 1. Obtenemos al usuario que está logueado actualmente desde el Token
        User currentUser = (User) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

        // 2. Le asignamos ese usuario a la transacción automáticamente
        saveTransaction.setUser(currentUser);

        // 3. Guardamos
        userTransactions.save(saveTransaction);

        return ResponseEntity.ok("Transacción guardada para el usuario: " + currentUser.getUsername());
    }

    @Override
    public void deleteTransaction(Long id) {
        userTransactions.deleteById(id);
    }

    @Override
    public void editTransaction(Long id, Transactions editTransaction) {
        Transactions updateTransaction = userTransactions.findById(id).orElse(null);
        if (updateTransaction != null) {
         updateTransaction.setAmount(editTransaction.getAmount());
         updateTransaction.setDate(editTransaction.getDate());
         updateTransaction.setDescription(editTransaction.getDescription());
         updateTransaction.setType(editTransaction.getType());
         updateTransaction.setUser(editTransaction.getUser());
         userTransactions.save(updateTransaction);
        }else {
            System.out.print("No se encontro transaccion");
        }
    }
}
