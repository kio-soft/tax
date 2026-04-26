package com.tax.nrt.modules.institution;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.tax.nrt.common.BaseEntity;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@Entity
@Table(name = "institution_tax_resident")
public class InstitutionTaxResident extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Column(name = "institution_name", nullable = false, length = 200)
    private String institutionName;

    @NotBlank
    @Column(name = "institution_type", nullable = false, length = 100)
    private String institutionType;

    @NotBlank
    @Column(name = "registration_number", nullable = false, length = 100)
    private String registrationNumber;

    @NotBlank
    @Column(name = "tax_resident_type", nullable = false, length = 50)
    private String taxResidentType;

    @Column(name = "resident_countries", length = 500)
    private String residentCountries;

    @Column(name = "taxpayer_identification_number", length = 100)
    private String taxpayerIdentificationNumber;

    @Column(name = "institution_address_country", length = 100)
    private String institutionAddressCountry;

    @Column(name = "institution_address_province", length = 100)
    private String institutionAddressProvince;

    @Column(name = "institution_address_city", length = 100)
    private String institutionAddressCity;

    @Column(name = "is_passive_nfe")
    private Boolean isPassiveNfe = Boolean.FALSE;

    @NotNull
    @Column(name = "declaration_date", nullable = false)
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate declarationDate;

    @NotBlank
    @Column(name = "authorizer_name", nullable = false, length = 100)
    private String authorizerName;

    @NotBlank
    @Column(name = "authorizer_position", nullable = false, length = 100)
    private String authorizerPosition;

    @Column(name = "is_valid")
    private Boolean isValid = Boolean.TRUE;
}
