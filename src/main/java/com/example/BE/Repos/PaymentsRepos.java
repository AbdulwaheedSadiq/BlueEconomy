package com.example.BE.Repos;

import com.example.BE.Models.Payments;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import javax.transaction.Transactional;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface PaymentsRepos extends JpaRepository<Payments, UUID> {
    void deletePaymentsByPaymentsId(UUID id);

    @Query("select p.ammountDebited from Payments p where p.paymentsId= :id")
    Integer deni(UUID id);

    @Transactional
    @Modifying
    @Query("update Payments p set p.ammountDebited= :ammount, p.paidBy = :paidBy where p.paymentsId = :id")
    void updatePayments(Integer ammount,String paidBy,UUID id);
}
