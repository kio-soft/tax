package com.tax.nrt.modules.institution;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface InstitutionTaxResidentRepository
        extends JpaRepository<InstitutionTaxResident, Long>, JpaSpecificationExecutor<InstitutionTaxResident> {
}
