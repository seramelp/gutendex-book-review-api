package com.morotech.bookreview.controller;

import com.morotech.bookreview.constant.ApiMessages;
import com.morotech.bookreview.constant.ApiPaths;
import com.morotech.bookreview.dto.common.ApiResponse;
import com.morotech.bookreview.dto.response.BookDetailsResponse;
import com.morotech.bookreview.dto.response.BookSearchResultResponse;
import com.morotech.bookreview.dto.response.MonthlyRatingResponse;
import com.morotech.bookreview.service.BookCatalogService;
import com.morotech.bookreview.service.ReviewService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(ApiPaths.BOOKS)
@RequiredArgsConstructor
public class BookController {

    private final BookCatalogService bookCatalogService;
    private final ReviewService reviewService;

    /**
     * Searches books by title using Gutendex.
     *
     * Example:
     * GET /api/books?title=frankenstein&page=1
     */
    @GetMapping
    public ApiResponse<BookSearchResultResponse> searchBooks(
            @RequestParam String title,
            @RequestParam(defaultValue = "1") Integer page
    ) {
        BookSearchResultResponse result = bookCatalogService.searchBooks(title, page);

        return ApiResponse.<BookSearchResultResponse>builder()
                .success(true)
                .message(ApiMessages.BOOKS_RETRIEVED)
                .data(result)
                .build();
    }

    /**
     * Returns book details combined with local reviews and average rating.
     *
     * Example:
     * GET /api/books/84
     */
    @GetMapping("/{bookId}")
    public ApiResponse<BookDetailsResponse> getBookDetails(@PathVariable Long bookId) {
        BookDetailsResponse details = bookCatalogService.getBookDetails(bookId);

        return ApiResponse.<BookDetailsResponse>builder()
                .success(true)
                .message(ApiMessages.BOOK_DETAILS_RETRIEVED)
                .data(details)
                .build();
    }

    /**
     * Returns monthly average rating for a specific book.
     *
     * Example:
     * GET /api/books/84/monthly-ratings
     */
    @GetMapping("/{bookId}/monthly-ratings")
    public ApiResponse<List<MonthlyRatingResponse>> getMonthlyRatings(@PathVariable Long bookId) {
        List<MonthlyRatingResponse> ratings = reviewService.getMonthlyRatings(bookId);

        return ApiResponse.<List<MonthlyRatingResponse>>builder()
                .success(true)
                .message(ApiMessages.MONTHLY_RATINGS_RETRIEVED)
                .data(ratings)
                .build();
    }
}
