package com.example.Full_Stack_Application.repository;

import com.example.Full_Stack_Application.entity.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;


@Repository
public interface TransactionRepo  extends JpaRepository<Transaction, Long> {

    List<Transaction> findByType(String type);
    List<Transaction> findByDate(LocalDate date);

    @Query("SELECT SUM(t.quantity) FROM Transaction t WHERE t.type = :type")
    Double getTotalQuantityByType(@Param("type") String type);


}
