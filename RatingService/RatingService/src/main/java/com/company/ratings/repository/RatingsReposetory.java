package com.company.ratings.repository;

import com.company.ratings.entity.Rating;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RatingsReposetory extends JpaRepository<Rating,String> {
    // Custom methods

    List<Rating> findByhotelId(String hotelId);
    List<Rating> findByuserId(String userId);
}
