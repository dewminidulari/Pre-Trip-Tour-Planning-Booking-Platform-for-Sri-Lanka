package com.ceyloncompass.adminside.utils;

import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;

public class PaginationUtils {
    private PaginationUtils() {}

    public static Pageable of(int page, int size, String sortBy, Sort.Direction direction) {
        int safePage = Math.max(page, 0);
        int safeSize = size <= 0 ? 20 : Math.min(size, 100);
        String safeSort = (sortBy == null || sortBy.isBlank()) ? "createdAt" : sortBy;
        Sort.Direction safeDir = direction == null ? Sort.Direction.DESC : direction;
        return PageRequest.of(safePage, safeSize, Sort.by(safeDir, safeSort));
    }
}
