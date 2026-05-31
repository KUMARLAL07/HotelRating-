package com.company.hotel.service;

import com.company.hotel.entity.Hotel;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public interface HotelService {

     Hotel create(Hotel hotel);

    List<Hotel> getAllHotel();

    Hotel getHotel(String hotelId);
}
