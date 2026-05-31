package com.company.ratings.controller;

import com.company.ratings.entity.Rating;
import com.company.ratings.service.RatingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/ratings")
public class RatingController {
    @Autowired
    private RatingService service;

    @PostMapping
    public ResponseEntity<Rating> createrating(@RequestBody Rating rating) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.creatRating(rating));
    }

    @GetMapping
    public ResponseEntity<List<Rating>> getRatings() {
        return ResponseEntity.ok(service.getRatings());
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<Rating>> getRatingsByUserId(@PathVariable String userId) {
        return ResponseEntity.ok(service.getRatingByUserId(userId));
    }

    @GetMapping("/hotels/{hotelId}")
    public ResponseEntity<List<Rating>> getRatingsByHotelId(@PathVariable String hotelId) {
        return ResponseEntity.ok(service.getRatingsByHotelId(hotelId));
    }
    @PutMapping("/{ratingId}")
    public ResponseEntity<Rating> updateRating(
            @PathVariable String ratingId,
            @RequestBody Rating rating) {

        return ResponseEntity.ok(
                service.updateRating(ratingId, rating)
        );
    }

    // DELETE
    @DeleteMapping("/{ratingId}")
    public ResponseEntity<Void> deleteRating(@PathVariable String ratingId) {
        service.deleteRating(ratingId);
        return ResponseEntity.noContent().build();
    }

}
