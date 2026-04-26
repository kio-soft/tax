package com.tax.nrt.modules.institution;

import com.tax.nrt.common.ApiResponse;
import com.tax.nrt.common.BusinessException;
import com.tax.nrt.common.PageResult;
import jakarta.persistence.criteria.Predicate;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/institution-tax-residents")
@RequiredArgsConstructor
public class InstitutionTaxResidentController {

    private final InstitutionTaxResidentRepository repository;

    @GetMapping
    public ApiResponse<PageResult<InstitutionTaxResident>> list(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) String institutionName,
            @RequestParam(required = false) String registrationNumber,
            @RequestParam(required = false) String taxResidentType) {
        Specification<InstitutionTaxResident> spec = (root, q, cb) -> {
            List<Predicate> ps = new ArrayList<>();
            if (institutionName != null && !institutionName.isBlank())
                ps.add(cb.like(root.get("institutionName"), "%" + institutionName + "%"));
            if (registrationNumber != null && !registrationNumber.isBlank())
                ps.add(cb.like(root.get("registrationNumber"), "%" + registrationNumber + "%"));
            if (taxResidentType != null && !taxResidentType.isBlank())
                ps.add(cb.equal(root.get("taxResidentType"), taxResidentType));
            return cb.and(ps.toArray(new Predicate[0]));
        };
        Page<InstitutionTaxResident> p = repository.findAll(spec,
                PageRequest.of(page - 1, size, Sort.by(Sort.Direction.DESC, "id")));
        return ApiResponse.ok(PageResult.from(p));
    }

    @GetMapping("/all")
    public ApiResponse<List<InstitutionTaxResident>> all() {
        return ApiResponse.ok(repository.findAll(Sort.by(Sort.Direction.DESC, "id")));
    }

    @GetMapping("/{id}")
    public ApiResponse<InstitutionTaxResident> get(@PathVariable Long id) {
        return ApiResponse.ok(repository.findById(id)
                .orElseThrow(() -> new BusinessException("记录不存在")));
    }

    @PostMapping
    public ApiResponse<InstitutionTaxResident> create(@RequestBody @Valid InstitutionTaxResident entity) {
        entity.setId(null);
        return ApiResponse.ok(repository.save(entity));
    }

    @PutMapping("/{id}")
    public ApiResponse<InstitutionTaxResident> update(@PathVariable Long id,
                                                     @RequestBody @Valid InstitutionTaxResident entity) {
        InstitutionTaxResident exists = repository.findById(id)
                .orElseThrow(() -> new BusinessException("记录不存在"));
        BeanUtils.copyProperties(entity, exists, "id", "createdAt", "updatedAt");
        return ApiResponse.ok(repository.save(exists));
    }

    @DeleteMapping("/{id}")
    public ApiResponse<Void> delete(@PathVariable Long id) {
        if (!repository.existsById(id)) throw new BusinessException("记录不存在");
        repository.deleteById(id);
        return ApiResponse.ok();
    }
}
