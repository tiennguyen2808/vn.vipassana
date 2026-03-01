package com.vn.vipassana.domain.customer.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import java.util.List;

/**
 * Generic Page DTO for pagination response
 */
@Data
@AllArgsConstructor
public class PageDto<T> {
    private List<T> content;
    private int pageNumber;
    private int pageSize;
    private long totalElements;
    private int totalPages;
    private boolean isLast;
}
