package com.tax.nrt.modules.account;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface FinancialAccountRepository
        extends JpaRepository<FinancialAccount, Long>, JpaSpecificationExecutor<FinancialAccount> {
    boolean existsByAccountNumber(String accountNumber);
}
