package com.company.ratings.service;

import com.company.ratings.entity.Rating;
import com.company.ratings.repository.RatingsReposetory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class RatingServiceImpl implements RatingService {
    @Autowired
    private RatingsReposetory reposetory;

    @Override
    public Rating creatRating(Rating ratings) {
        String uuid = UUID.randomUUID().toString();
        ratings.setRatingId(uuid);
        return reposetory.save(ratings);
    }

    @Override
    public List<Rating> getRatings() {
        return reposetory.findAll();
    }

    @Override
    public List<Rating> getRatingByUserId(String userId) {
        return reposetory.findByuserId(userId);
    }

    @Override
    public List<Rating> getRatingsByHotelId(String hotelId) {
        return reposetory.findByhotelId(hotelId);
    }

    @Override
    public Rating updateRating(String ratingId, Rating rating) {

        Rating existingRating = reposetory.findById(ratingId)
                .orElseThrow(() -> new RuntimeException("Rating not found"));

        existingRating.setRatings(rating.getRatings());
        existingRating.setFeedback(rating.getFeedback());

        return reposetory.save(existingRating);
    }

    @Override
    public void deleteRating(String ratingId) {
        reposetory.deleteById(ratingId);
    }
}
