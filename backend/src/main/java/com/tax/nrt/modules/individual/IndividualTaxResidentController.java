package com.tax.nrt.modules.individual;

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
@RequestMapping("/individual-tax-residents")
@RequiredArgsConstructor
public class IndividualTaxResidentController {

    private final IndividualTaxResidentRepository repository;

    @GetMapping
    public ApiResponse<PageResult<IndividualTaxResident>> list(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) String name,
            @RequestParam(required = false) String idNumber,
            @RequestParam(required = false) String taxResidentType) {
        Specification<IndividualTaxResident> spec = (root, q, cb) -> {
            List<Predicate> ps = new ArrayList<>();
            if (name != null && !name.isBlank()) ps.add(cb.like(root.get("name"), "%" + name + "%"));
            if (idNumber != null && !idNumber.isBlank()) ps.add(cb.like(root.get("idNumber"), "%" + idNumber + "%"));
            if (taxResidentType != null && !taxResidentType.isBlank())
                ps.add(cb.equal(root.get("taxResidentType"), taxResidentType));
            return cb.and(ps.toArray(new Predicate[0]));
        };
        Page<IndividualTaxResident> p = repository.findAll(spec,
                PageRequest.of(page - 1, size, Sort.by(Sort.Direction.DESC, "id")));
        return ApiResponse.ok(PageResult.from(p));
    }

    @GetMapping("/{id}")
    public ApiResponse<IndividualTaxResident> get(@PathVariable Long id) {
        return ApiResponse.ok(repository.findById(id)
                .orElseThrow(() -> new BusinessException("记录不存在")));
    }

    @PostMapping
    public ApiResponse<IndividualTaxResident> create(@RequestBody @Valid IndividualTaxResident entity) {
        entity.setId(null);
        return ApiResponse.ok(repository.save(entity));
    }

    @PutMapping("/{id}")
    public ApiResponse<IndividualTaxResident> update(@PathVariable Long id,
                                                    @RequestBody @Valid IndividualTaxResident entity) {
        IndividualTaxResident exists = repository.findById(id)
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
