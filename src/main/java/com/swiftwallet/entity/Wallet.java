package com.swiftwallet.entity;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Wallet {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long Id;

    @Column(nullable = false, precision = 19, scale = 2)
    private BigDecimal balanceNaira = BigDecimal.ZERO;

    private Long Version;

    @OneToOne
    @JoinColumn(name =  "user_id", nullable = false, unique = true)
    private User user;


}
