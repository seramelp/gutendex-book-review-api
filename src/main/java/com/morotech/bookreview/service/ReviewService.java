package com.morotech.bookreview.service;

import com.morotech.bookreview.client.GutendexApiClient;
import com.morotech.bookreview.dto.request.CreateReviewRequest;
import com.morotech.bookreview.dto.response.*;
import com.morotech.bookreview.entity.Review;
import com.morotech.bookreview.mapper.ReviewMapper;
import com.morotech.bookreview.repository.ReviewRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.YearMonth;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class ReviewService {

    private final ReviewRepository reviewRepository;
    private final ReviewMapper reviewMapper;
    private final GutendexApiClient gutendexApiClient;

    /**
     * Creates a review for a Gutendex book.
     *
     * It first checks that the book exists in Gutendex.
     */
    @Transactional
    public ReviewResponse createReview(CreateReviewRequest request) {
        log.info("Creating review for bookId={}", request.getBookId());

        gutendexApiClient.getBookById(request.getBookId());

        Review review = reviewMapper.toEntity(request);
        Review savedReview = reviewRepository.save(review);

        return reviewMapper.toResponse(savedReview);
    }

    /**
     * Returns all reviews stored locally for a specific book.
     */
    @Transactional(readOnly = true)
    public List<ReviewResponse> getReviewsByBookId(Long bookId) {
        return reviewRepository.findByBookId(bookId)
                .stream()
                .map(reviewMapper::toResponse)
                .toList();
    }

    /**
     * Calculates the average rating for a specific book.
     */
    @Transactional(readOnly = true)
    public Double calculateAverageRating(Long bookId) {
        return reviewRepository.calculateAverageRatingByBookId(bookId);
    }

    /**
     * Returns the top N books based on local review averages.
     */
    @Transactional(readOnly = true)
    public List<TopRatedBookResponse> getTopRatedBooks(int limit) {
        return reviewRepository.findTopRatedBooks(PageRequest.of(0, limit));
    }

    /**
     * Returns the monthly average rating for a specific book.
     */
    @Transactional(readOnly = true)
    public List<MonthlyRatingResponse> getMonthlyRatings(Long bookId) {

        //Validation process of the book
        gutendexApiClient.validateBookExists(bookId);

        return reviewRepository.findByBookId(bookId)
                .stream()
                .filter(review -> review.getCreatedAt() != null)
                .collect(Collectors.groupingBy(
                        review -> YearMonth.from(review.getCreatedAt())
                ))
                .entrySet()
                .stream()
                .sorted(Map.Entry.comparingByKey())
                .map(entry -> {
                    double average = entry.getValue()
                            .stream()
                            .mapToInt(Review::getRating)
                            .average()
                            .orElse(0);

                    return MonthlyRatingResponse.builder()
                            .month(entry.getKey().toString())
                            .averageRating(average)
                            .reviewCount((long) entry.getValue().size())
                            .build();
                })
                .toList();
    }
}
