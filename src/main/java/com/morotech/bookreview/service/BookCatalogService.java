package com.morotech.bookreview.service;

import com.morotech.bookreview.client.GutendexApiClient;
import com.morotech.bookreview.dto.response.*;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class BookCatalogService {

    private final GutendexApiClient gutendexApiClient;
    private final ReviewService reviewService;

    /**
     * Searches books by title using Gutendex.
     */
    public BookSearchResultResponse searchBooks(String title, Integer page) {
        log.info("Searching books. title={}, page={}", title, page);
        return gutendexApiClient.searchBooks(title, page);
    }

    /**
     * Combines Gutendex book metadata with local reviews and average rating.
     */
    public BookDetailsResponse getBookDetails(Long bookId) {
        log.info("Retrieving book details. bookId={}", bookId);

        BookSummaryResponse book = gutendexApiClient.getBookById(bookId);
        List<ReviewResponse> reviews = reviewService.getReviewsByBookId(bookId);
        Double averageRating = reviewService.calculateAverageRating(bookId);

        return BookDetailsResponse.builder()
                .id(book.getId())
                .title(book.getTitle())
                .authors(book.getAuthors())
                .languages(book.getLanguages())
                .downloadCount(book.getDownloadCount())
                .averageRating(averageRating)
                .reviews(reviews)
                .build();
    }
}
