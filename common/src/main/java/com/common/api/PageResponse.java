package com.common.api;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Sort;

import java.util.List;
import java.util.function.Function;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PageResponse<T> {

    private List<T> items;
    private int page;
    private int size;
    private long totalElements;
    private int totalPages;
    private boolean first;
    private boolean last;
    private boolean hasNext;
    private boolean hasPrevious;
    private String sortBy;
    private String sortDir;

    // ===== đã có từ trước =====
    public static <T> PageResponse<T> of(Page<T> page) {
        return of(page, page.getContent());
    }

    public static <T> PageResponse<T> of(Page<?> page, List<T> items) {
        String sortBy = null;
        String sortDir = null;

        Sort sort = page.getSort();
        if (sort.isSorted()) {
            Sort.Order order = sort.iterator().next();
            sortBy = order.getProperty();
            sortDir = order.getDirection().name();
        }

        return PageResponse.<T>builder()
                .items(items)
                .page(page.getNumber())
                .size(page.getSize())
                .totalElements(page.getTotalElements())
                .totalPages(page.getTotalPages())
                .first(page.isFirst())
                .last(page.isLast())
                .hasNext(page.hasNext())
                .hasPrevious(page.hasPrevious())
                .sortBy(sortBy)
                .sortDir(sortDir)
                .build();
    }

    // ===== thêm mới: helper map =====
    public static <E, T> PageResponse<T> map(Page<E> page, Function<E, T> mapper) {
        List<T> items = page.stream()
                .map(mapper)
                .toList();
        return of(page, items);
    }
}
