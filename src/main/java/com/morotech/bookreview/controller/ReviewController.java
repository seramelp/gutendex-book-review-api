package com.morotech.bookreview.controller;

import com.morotech.bookreview.constant.ApiMessages;
import com.morotech.bookreview.constant.ApiPaths;
import com.morotech.bookreview.dto.common.ApiResponse;
import com.morotech.bookreview.dto.request.CreateReviewRequest;
import com.morotech.bookreview.dto.response.ReviewResponse;
import com.morotech.bookreview.dto.response.TopRatedBookResponse;
import com.morotech.bookreview.service.ReviewService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(ApiPaths.REVIEWS)
@RequiredArgsConstructor
public class ReviewController {

    private final ReviewService reviewService;

    /**
     * Creates a new review for a Gutendex book.
     *
     * Example:
     * POST /api/reviews
     */
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ApiResponse<ReviewResponse> createReview(@Valid @RequestBody CreateReviewRequest request) {
        ReviewResponse review = reviewService.createReview(request);

        return ApiResponse.<ReviewResponse>builder()
                .success(true)
                .message(ApiMessages.REVIEW_CREATED)
                .data(review)
                .build();
    }

    /**
     * Returns the top rated books based on local reviews.
     *
     * Example:
     * GET /api/reviews/top-rated?limit=5
     */
    @GetMapping("/top-rated")
    public ApiResponse<List<TopRatedBookResponse>> getTopRatedBooks(
            @RequestParam(defaultValue = "10") int limit
    ) {
        List<TopRatedBookResponse> books = reviewService.getTopRatedBooks(limit);

        return ApiResponse.<List<TopRatedBookResponse>>builder()
                .success(true)
                .message(ApiMessages.TOP_RATED_BOOKS_RETRIEVED)
                .data(books)
                .build();
    }
}
