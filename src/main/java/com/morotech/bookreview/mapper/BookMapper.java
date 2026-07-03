package com.morotech.bookreview.mapper;

import com.morotech.bookreview.client.dto.GutendexAuthorResponse;
import com.morotech.bookreview.client.dto.GutendexBookResponse;
import com.morotech.bookreview.client.dto.GutendexSearchResponse;
import com.morotech.bookreview.dto.response.*;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class BookMapper {

    /**
     * Maps Gutendex search response to our API search response.
     */
    public BookSearchResultResponse toSearchResult(GutendexSearchResponse response) {
        if (response == null) {
            return BookSearchResultResponse.builder()
                    .totalBooks(0)
                    .books(List.of())
                    .build();
        }

        return BookSearchResultResponse.builder()
                .totalBooks(response.count())
                .nextPage(response.next())
                .previousPage(response.previous())
                .books(toBookSummaries(response.results()))
                .build();
    }

    /**
     * Maps a list of Gutendex books to our public book summaries.
     */
    public List<BookSummaryResponse> toBookSummaries(List<GutendexBookResponse> books) {
        if (books == null) {
            return List.of();
        }

        return books.stream()
                .map(this::toBookSummary)
                .toList();
    }

    /**
     * Maps one Gutendex book to our public book summary.
     */
    public BookSummaryResponse toBookSummary(GutendexBookResponse book) {
        return BookSummaryResponse.builder()
                .id(book.id())
                .title(book.title())
                .authors(toAuthors(book.authors()))
                .languages(book.languages())
                .downloadCount(book.downloadCount())
                .build();
    }

    /**
     * Maps Gutendex author objects to public author response.
     */
    private List<AuthorResponse> toAuthors(List<GutendexAuthorResponse> authors) {
        if (authors == null) {
            return List.of();
        }

        return authors.stream()
                .map(author -> AuthorResponse.builder()
                        .name(author.name())
                        .birthYear(author.birthYear())
                        .deathYear(author.deathYear())
                        .build()
                )
                .toList();
    }
}

