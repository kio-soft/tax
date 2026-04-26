package com.tax.nrt.common;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.domain.Page;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PageResult<T> {
    private List<T> records;
    private long total;
    private int page;
    private int size;

    public static <T> PageResult<T> from(Page<T> p) {
        return new PageResult<>(p.getContent(), p.getTotalElements(), p.getNumber() + 1, p.getSize());
    }
}
