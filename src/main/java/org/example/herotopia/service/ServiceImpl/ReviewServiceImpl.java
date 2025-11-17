package org.example.herotopia.service.ServiceImpl;

import org.example.herotopia.entity.Review;
import org.example.herotopia.repository.ReviewRepository;
import org.example.herotopia.service.ReviewService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Service

public class ReviewServiceImpl implements ReviewService {

@Autowired
    private ReviewRepository reviewRepository;

    @Override
    public Review createReview(Review review) {
        review.setDate(new Date());
        return reviewRepository.save(review);
    }

    @Override
    public Review getReviewById(Long id) {
        return reviewRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Review not found"));
    }

    @Override
    public List<Review> getAllReviews() {
        return reviewRepository.findAll();
    }

    @Override
    public Review updateReview(Long id, Review updatedReview) {
        Review review = getReviewById(id);

        review.setRating(updatedReview.getRating());
        review.setComment(updatedReview.getComment());

        return reviewRepository.save(review);
    }

    @Override
    public void deleteReview(Long id) {
        reviewRepository.deleteById(id);
    }
}