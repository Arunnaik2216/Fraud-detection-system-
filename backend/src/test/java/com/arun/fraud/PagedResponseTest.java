package com.arun.fraud;

import com.arun.fraud.dto.PagedResponse;
import org.junit.jupiter.api.Test;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class PagedResponseTest {

  @Test
  void fromCopiesPageInfoForTheFrontend() {
    // Page 1 (second page), 2 items per page, 5 items in total.
    var springPage = new PageImpl<>(List.of("c", "d"),
        PageRequest.of(1, 2), 5);

    var response = PagedResponse.from(springPage);

    assertEquals(List.of("c", "d"), response.content());
    assertEquals(1, response.page());
    assertEquals(2, response.size());
    assertEquals(5, response.totalElements());
    assertEquals(3, response.totalPages());
    assertTrue(response.hasNext());
  }

  @Test
  void lastPageHasNoNext() {
    var springPage = new PageImpl<>(List.of("e"),
        PageRequest.of(2, 2), 5);

    assertFalse(PagedResponse.from(springPage).hasNext());
  }

  @Test
  void negativePageIsRejected() {
    assertThrows(IllegalArgumentException.class,
        () -> PagedResponse.pageable(-1, 20));
  }

  @Test
  void tooBigPageIsRejected() {
    // Stops one call from pulling the whole table.
    assertThrows(IllegalArgumentException.class,
        () -> PagedResponse.pageable(0, PagedResponse.MAX_SIZE + 1));
  }

  @Test
  void normalPageIsAccepted() {
    var pageable = PagedResponse.pageable(0, 20);
    assertEquals(0, pageable.getPageNumber());
    assertEquals(20, pageable.getPageSize());
  }
}
