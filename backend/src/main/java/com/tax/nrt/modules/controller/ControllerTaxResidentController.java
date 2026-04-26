package com.tax.nrt.modules.controller;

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
@RequestMapping("/controller-tax-residents")
@RequiredArgsConstructor
public class ControllerTaxResidentController {

    private final ControllerTaxResidentRepository repository;

    @GetMapping
    public ApiResponse<PageResult<ControllerTaxResident>> list(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) String name,
            @RequestParam(required = false) Long institutionId,
            @RequestParam(required = false) String taxResidentType) {
        Specification<ControllerTaxResident> spec = (root, q, cb) -> {
            List<Predicate> ps = new ArrayList<>();
            if (name != null && !name.isBlank()) ps.add(cb.like(root.get("name"), "%" + name + "%"));
            if (institutionId != null) ps.add(cb.equal(root.get("institutionId"), institutionId));
            if (taxResidentType != null && !taxResidentType.isBlank())
                ps.add(cb.equal(root.get("taxResidentType"), taxResidentType));
            return cb.and(ps.toArray(new Predicate[0]));
        };
        Page<ControllerTaxResident> p = repository.findAll(spec,
                PageRequest.of(page - 1, size, Sort.by(Sort.Direction.DESC, "id")));
        return ApiResponse.ok(PageResult.from(p));
    }

    @GetMapping("/{id}")
    public ApiResponse<ControllerTaxResident> get(@PathVariable Long id) {
        return ApiResponse.ok(repository.findById(id)
                .orElseThrow(() -> new BusinessException("记录不存在")));
    }

    @PostMapping
    public ApiResponse<ControllerTaxResident> create(@RequestBody @Valid ControllerTaxResident entity) {
        entity.setId(null);
        return ApiResponse.ok(repository.save(entity));
    }

    @PutMapping("/{id}")
    public ApiResponse<ControllerTaxResident> update(@PathVariable Long id,
                                                    @RequestBody @Valid ControllerTaxResident entity) {
        ControllerTaxResident exists = repository.findById(id)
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
