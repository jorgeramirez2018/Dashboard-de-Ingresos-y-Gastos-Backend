package com.example.pruebaDavivienda.Repository;

import com.example.pruebaDavivienda.Model.Transactions;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserTransactions extends JpaRepository<Transactions,Long> {
}
