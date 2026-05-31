package com.company.ratings.service;

import com.company.ratings.entity.Rating;

import java.util.List;

public interface RatingService {

    Rating creatRating(Rating ratings);

    List<Rating> getRatings();

    List<Rating> getRatingByUserId(String userId);

    List<Rating> getRatingsByHotelId(String hotelId);

    Rating updateRating(String ratingId, Rating rating);

    void deleteRating(String ratingId);
}
