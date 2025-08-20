package com.swiftwallet.entity;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigInteger;
import java.time.Instant;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class LedgerEntry {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id; // Fixed: lowercase 'i'

    @Column(nullable = false)
    private Long userId; // Fixed: lowercase 'u'

    @Column(nullable = false)
    private BigInteger amountKobo; // Fixed: lowercase 'a'

    @ManyToOne
    @JoinColumn(name = "wallet_id", nullable = false)
    private Wallet wallet;

    @Enumerated(EnumType.STRING) // Added for type safety
    @Column(nullable = false)
    private EntryDirection direction; // Changed to enum

    @Column(nullable = false)
    private String referenceId;

    @Column(nullable = false)
    private String idempotenceKey;

    @Column(nullable = false, updatable = false)
    private Instant createdAt = Instant.now();

    @ManyToOne
    @JoinColumn(name = "transaction_id", nullable = false)
    private Transaction transaction;
}

// Add this enum class in the same file or separate file
enum EntryDirection {
    DEBIT, CREDIT
}