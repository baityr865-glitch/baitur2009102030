package com.example.baitur20091020.repository;

import com.example.baitur20091020.entity.AppUser;
import com.example.baitur20091020.entity.WalletTransaction;
import com.example.baitur20091020.enums.TransactionStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;
import java.util.List;

public interface WalletTransactionRepository extends JpaRepository<WalletTransaction, Long> {

    List<WalletTransaction> findAllBySenderOrReceiverOrderByCreatedAtDesc(AppUser sender, AppUser receiver);

    List<WalletTransaction> findAllByStatusOrderByCreatedAtDesc(TransactionStatus status);

    @Query("""
            select t from WalletTransaction t
            where (t.sender = :user or t.receiver = :user)
            and t.createdAt between :dateFrom and :dateTo
            and (
                :counterparty is null
                or lower(t.counterpartyName) like lower(concat('%', :counterparty, '%'))
                or lower(t.counterpartyAccount) like lower(concat('%', :counterparty, '%'))
            )
            order by t.createdAt desc
            """)
    List<WalletTransaction> findUserTransactionsFiltered(@Param("user") AppUser user,
                                                         @Param("dateFrom") LocalDateTime dateFrom,
                                                         @Param("dateTo") LocalDateTime dateTo,
                                                         @Param("counterparty") String counterparty);
}

