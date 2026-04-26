package com.tax.nrt.modules.account;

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
@RequestMapping("/financial-accounts")
@RequiredArgsConstructor
public class FinancialAccountController {

    private final FinancialAccountRepository repository;

    @GetMapping
    public ApiResponse<PageResult<FinancialAccount>> list(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) String accountNumber,
            @RequestParam(required = false) String accountType,
            @RequestParam(required = false) String accountHolderType,
            @RequestParam(required = false) Long financialInstitutionId) {
        Specification<FinancialAccount> spec = (root, q, cb) -> {
            List<Predicate> ps = new ArrayList<>();
            if (accountNumber != null && !accountNumber.isBlank())
                ps.add(cb.like(root.get("accountNumber"), "%" + accountNumber + "%"));
            if (accountType != null && !accountType.isBlank())
                ps.add(cb.equal(root.get("accountType"), accountType));
            if (accountHolderType != null && !accountHolderType.isBlank())
                ps.add(cb.equal(root.get("accountHolderType"), accountHolderType));
            if (financialInstitutionId != null)
                ps.add(cb.equal(root.get("financialInstitutionId"), financialInstitutionId));
            return cb.and(ps.toArray(new Predicate[0]));
        };
        Page<FinancialAccount> p = repository.findAll(spec,
                PageRequest.of(page - 1, size, Sort.by(Sort.Direction.DESC, "id")));
        return ApiResponse.ok(PageResult.from(p));
    }

    @GetMapping("/{id}")
    public ApiResponse<FinancialAccount> get(@PathVariable Long id) {
        return ApiResponse.ok(repository.findById(id)
                .orElseThrow(() -> new BusinessException("记录不存在")));
    }

    @PostMapping
    public ApiResponse<FinancialAccount> create(@RequestBody @Valid FinancialAccount entity) {
        if (repository.existsByAccountNumber(entity.getAccountNumber())) {
            throw new BusinessException("账户号码已存在");
        }
        entity.setId(null);
        return ApiResponse.ok(repository.save(entity));
    }

    @PutMapping("/{id}")
    public ApiResponse<FinancialAccount> update(@PathVariable Long id,
                                               @RequestBody @Valid FinancialAccount entity) {
        FinancialAccount exists = repository.findById(id)
                .orElseThrow(() -> new BusinessException("记录不存在"));
        if (!exists.getAccountNumber().equals(entity.getAccountNumber())
                && repository.existsByAccountNumber(entity.getAccountNumber())) {
            throw new BusinessException("账户号码已存在");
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
