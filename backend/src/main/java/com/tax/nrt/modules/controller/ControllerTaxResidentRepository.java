package com.tax.nrt.modules.controller;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface ControllerTaxResidentRepository
        extends JpaRepository<ControllerTaxResident, Long>, JpaSpecificationExecutor<ControllerTaxResident> {
}
