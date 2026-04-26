package com.tax.nrt.modules.financial;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface FinancialInstitutionRepository
        extends JpaRepository<FinancialInstitution, Long>, JpaSpecificationExecutor<FinancialInstitution> {
    boolean existsByInstitutionCode(String institutionCode);
}
