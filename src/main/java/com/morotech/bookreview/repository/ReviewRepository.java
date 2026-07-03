package com.morotech.bookreview.repository;

import com.morotech.bookreview.dto.response.MonthlyRatingResponse;
import com.morotech.bookreview.dto.response.TopRatedBookResponse;
import com.morotech.bookreview.entity.Review;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;

import java.util.List;

public interface ReviewRepository extends JpaRepository<Review, Long> {

    /**
     * Finds all reviews created for a specific Gutendex book id.
     */
    List<Review> findByBookId(Long bookId);

    /**
     * Calculates the average rating for one book.
     */
    @Query("""
            SELECT COALESCE(AVG(r.rating), 0)
            FROM Review r
            WHERE r.bookId = :bookId
            """)
    Double calculateAverageRatingByBookId(Long bookId);

    /**
     * Returns the top rated books based on local reviews.
     */
    @Query("""
            SELECT new com.morotech.bookreview.dto.response.TopRatedBookResponse(
                r.bookId,
                AVG(r.rating),
                COUNT(r)
            )
            FROM Review r
            GROUP BY r.bookId
            ORDER BY AVG(r.rating) DESC, COUNT(r) DESC
            """)
    List<TopRatedBookResponse> findTopRatedBooks(Pageable pageable);


}
