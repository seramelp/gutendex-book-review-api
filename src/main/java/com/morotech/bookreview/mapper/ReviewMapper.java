package com.morotech.bookreview.mapper;

import com.morotech.bookreview.dto.request.CreateReviewRequest;
import com.morotech.bookreview.dto.response.ReviewResponse;
import com.morotech.bookreview.entity.Review;
import org.springframework.stereotype.Component;

@Component
public class ReviewMapper {

    /**
     * Converts the create review request to a Review entity.
     */
    public Review toEntity(CreateReviewRequest request) {
        return Review.builder()
                .bookId(request.getBookId())
                .rating(request.getRating())
                .reviewText(request.getReviewText())
                .build();
    }

    /**
     * Converts a Review entity to the response returned by the API.
     */
    public ReviewResponse toResponse(Review review) {
        return ReviewResponse.builder()
                .id(review.getId())
                .bookId(review.getBookId())
                .rating(review.getRating())
                .reviewText(review.getReviewText())
                .createdAt(review.getCreatedAt())
                .build();
    }
}
