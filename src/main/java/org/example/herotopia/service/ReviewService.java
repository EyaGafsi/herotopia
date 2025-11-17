package org.example.herotopia.service;

import org.example.herotopia.entity.Review;

import java.util.List;

public interface ReviewService {
    Review createReview(Review review);

    Review getReviewById(Long id);

    List<Review> getAllReviews();

    Review updateReview(Long id, Review updatedReview);

    void deleteReview(Long id);
}
