package com.tax.nrt.modules.account;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.tax.nrt.common.BaseEntity;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@Setter
@Entity
@Table(name = "financial_account")
public class FinancialAccount extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Column(name = "account_number", nullable = false, unique = true, length = 100)
    private String accountNumber;

    @NotBlank
    @Column(name = "account_type", nullable = false, length = 100)
    private String accountType;

    @Column(name = "financial_institution_id")
    private Long financialInstitutionId;

    @NotBlank
    @Column(name = "account_holder_type", nullable = false, length = 50)
    private String accountHolderType;

    @Column(name = "account_holder_id")
    private Long accountHolderId;

    @Column(name = "account_balance", precision = 20, scale = 2)
    private BigDecimal accountBalance = BigDecimal.ZERO;

    @NotNull
    @Column(name = "opening_date", nullable = false)
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate openingDate;

    @Column(name = "is_active")
    private Boolean isActive = Boolean.TRUE;
}
