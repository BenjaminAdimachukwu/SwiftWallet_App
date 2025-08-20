package com.swiftwallet.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
public class Transaction {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private  Long id;

    // Type of transaction (TRANSFER, DEPOSIT, WITHDRAWAL, etc.)
    @Column(nullable = false, length = 20)
    private String type;

    @Column(nullable = false)
    private BigDecimal amount;

    @Column(nullable = false)
    private Instant createdAt = Instant.now();

    // Transaction status (PENDING, SUCCESS, FAILED)
    @Column(nullable = false, length = 20)

    private String status = "PENDING";

    // Reference for idempotency & external reconciliation
    @Column(nullable = false, unique = true, length = 100)
    private String referenceId;

    // Link to source wallet
    @ManyToOne
    @JoinColumn(name = "source_wallet_id")
    private Wallet sourceWallet;

    // Link to destination wallet (nullable for withdrawals/deposits)
    @ManyToOne
    @JoinColumn(name = "destination_wallet_id")
    private Wallet destinationWallet;

    // Double-entry bookkeeping records
    @OneToMany(mappedBy = "transaction", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<LedgerEntry> ledgerEntries = new ArrayList<>();
}
