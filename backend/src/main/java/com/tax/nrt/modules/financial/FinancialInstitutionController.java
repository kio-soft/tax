package com.tax.nrt.modules.financial;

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
@RequestMapping("/financial-institutions")
@RequiredArgsConstructor
public class FinancialInstitutionController {

    private final FinancialInstitutionRepository repository;

    @GetMapping
    public ApiResponse<PageResult<FinancialInstitution>> list(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) String institutionName,
            @RequestParam(required = false) String institutionCode,
            @RequestParam(required = false) String institutionType) {
        Specification<FinancialInstitution> spec = (root, q, cb) -> {
            List<Predicate> ps = new ArrayList<>();
            if (institutionName != null && !institutionName.isBlank())
                ps.add(cb.like(root.get("institutionName"), "%" + institutionName + "%"));
            if (institutionCode != null && !institutionCode.isBlank())
                ps.add(cb.like(root.get("institutionCode"), "%" + institutionCode + "%"));
            if (institutionType != null && !institutionType.isBlank())
                ps.add(cb.equal(root.get("institutionType"), institutionType));
            return cb.and(ps.toArray(new Predicate[0]));
        };
        Page<FinancialInstitution> p = repository.findAll(spec,
                PageRequest.of(page - 1, size, Sort.by(Sort.Direction.DESC, "id")));
        return ApiResponse.ok(PageResult.from(p));
    }

    @GetMapping("/all")
    public ApiResponse<List<FinancialInstitution>> all() {
        return ApiResponse.ok(repository.findAll(Sort.by(Sort.Direction.DESC, "id")));
    }

    @GetMapping("/{id}")
    public ApiResponse<FinancialInstitution> get(@PathVariable Long id) {
        return ApiResponse.ok(repository.findById(id)
                .orElseThrow(() -> new BusinessException("记录不存在")));
    }

    @PostMapping
    public ApiResponse<FinancialInstitution> create(@RequestBody @Valid FinancialInstitution entity) {
        if (repository.existsByInstitutionCode(entity.getInstitutionCode())) {
            throw new BusinessException("机构代码已存在");
        }
        entity.setId(null);
        return ApiResponse.ok(repository.save(entity));
    }

    @PutMapping("/{id}")
    public ApiResponse<FinancialInstitution> update(@PathVariable Long id,
                                                   @RequestBody @Valid FinancialInstitution entity) {
        FinancialInstitution exists = repository.findById(id)
                .orElseThrow(() -> new BusinessException("记录不存在"));
        if (!exists.getInstitutionCode().equals(entity.getInstitutionCode())
                && repository.existsByInstitutionCode(entity.getInstitutionCode())) {
            throw new BusinessException("机构代码已存在");
        }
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
