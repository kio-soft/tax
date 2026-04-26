package com.tax.nrt.modules.controller;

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
@Table(name = "controller_tax_resident")
public class ControllerTaxResident extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "institution_id")
    private Long institutionId;

    @NotBlank
    @Column(nullable = false, length = 100)
    private String name;

    @NotBlank
    @Column(name = "id_type", nullable = false, length = 50)
    private String idType;

    @NotBlank
    @Column(name = "id_number", nullable = false, length = 100)
    private String idNumber;

    @NotBlank
    @Column(name = "control_type", nullable = false, length = 100)
    private String controlType;

    @Column(name = "control_percentage", precision = 5, scale = 2)
    private BigDecimal controlPercentage;

    @NotBlank
    @Column(name = "tax_resident_type", nullable = false, length = 50)
    private String taxResidentType;

    @Column(name = "resident_countries", length = 500)
    private String residentCountries;

    @Column(name = "taxpayer_identification_number", length = 100)
    private String taxpayerIdentificationNumber;

    @Column(name = "current_address_country", length = 100)
    private String currentAddressCountry;

    @Column(name = "current_address_province", length = 100)
    private String currentAddressProvince;

    @Column(name = "current_address_city", length = 100)
    private String currentAddressCity;

    @Column(name = "birth_place_country", length = 100)
    private String birthPlaceCountry;

    @Column(name = "birth_place_province", length = 100)
    private String birthPlaceProvince;

    @Column(name = "birth_place_city", length = 100)
    private String birthPlaceCity;

    @NotNull
    @Column(name = "declaration_date", nullable = false)
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate declarationDate;

    @Column(name = "is_valid")
    private Boolean isValid = Boolean.TRUE;
}
