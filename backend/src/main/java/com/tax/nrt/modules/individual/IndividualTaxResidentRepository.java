package com.tax.nrt.modules.individual;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface IndividualTaxResidentRepository
        extends JpaRepository<IndividualTaxResident, Long>, JpaSpecificationExecutor<IndividualTaxResident> {
}
