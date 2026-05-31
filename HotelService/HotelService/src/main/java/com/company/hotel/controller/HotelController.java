package com.company.hotel.controller;

import com.company.hotel.entity.Hotel;
import com.company.hotel.service.HotelService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/hotels")
public class HotelController {
    @Autowired
    private HotelService hotelService;
    //Create
    @PostMapping
    public ResponseEntity<Hotel> crrateHotel(@RequestBody Hotel hotel1){
        Hotel hotel = hotelService.create(hotel1);
        return ResponseEntity.status(HttpStatus.CREATED).body(hotel);
    }
    @GetMapping("/{hotelId}")
    public ResponseEntity<Hotel> getHotelById(@PathVariable String hotelId){
        Hotel hotel2 = hotelService.getHotel(hotelId);
        return ResponseEntity.ok(hotel2);
    }
    @GetMapping("/all")
    public ResponseEntity<List<Hotel>> GetAllHotels(){
        return ResponseEntity.ok(hotelService.getAllHotel());
    }

}
