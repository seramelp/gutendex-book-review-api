package com.morotech.bookreview.dto.response;

import lombok.*;

import java.util.List;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BookSearchResultResponse {

    private Integer totalBooks;

    private String nextPage;

    private String previousPage;

    private List<BookSummaryResponse> books;
}
