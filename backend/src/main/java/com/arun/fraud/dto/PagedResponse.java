package com.arun.fraud.dto;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

import java.util.List;

// One page of a long list, plus enough info for the frontend
// to show "page 2 of 5" and a Next button.
// Without this, GET /api/transactions would send every row in
// the table once the table grows. That is slow for the database
// (DBMS: LIMIT/OFFSET) and slow on the network too.
public record PagedResponse<T>(List<T> content, int page, int size,
                               long totalElements, int totalPages,
                               boolean hasNext) {

  // Biggest page we allow. A client asking for size=100000
  // should not be able to pull the whole table in one call.
  public static final int MAX_SIZE = 50;

  public static <T> PagedResponse<T> from(Page<T> result) {
    return new PagedResponse<>(result.getContent(), result.getNumber(),
        result.getSize(), result.getTotalElements(),
        result.getTotalPages(), result.hasNext());
  }

  // Check the page numbers first, then build the Pageable
  // Spring Data uses to add LIMIT/OFFSET to the query.
  // Bad values throw IllegalArgumentException, which
  // GlobalExceptionHandler turns into a clean 400 ApiError.
  public static Pageable pageable(int page, int size) {
    if (page < 0) {
      throw new IllegalArgumentException("page must be 0 or more");
    }
    if (size < 1 || size > MAX_SIZE) {
      throw new IllegalArgumentException(
          "size must be between 1 and " + MAX_SIZE);
    }
    return PageRequest.of(page, size);
  }
}
