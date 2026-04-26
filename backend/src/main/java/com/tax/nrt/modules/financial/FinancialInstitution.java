package com.tax.nrt.modules.financial;

import com.tax.nrt.common.BaseEntity;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "financial_institution")
public class FinancialInstitution extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Column(name = "institution_name", nullable = false, length = 200)
    private String institutionName;

    @NotBlank
    @Column(name = "institution_code", nullable = false, unique = true, length = 100)
    private String institutionCode;

    @NotBlank
    @Column(name = "institution_type", nullable = false, length = 100)
    private String institutionType;

    @Column(name = "contact_person", length = 100)
    private String contactPerson;

    @Column(name = "contact_phone", length = 50)
    private String contactPhone;

    @Column(name = "is_valid")
    private Boolean isValid = Boolean.TRUE;
}
