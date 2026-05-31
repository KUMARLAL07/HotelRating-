package com.company.hotel.service;

import com.company.hotel.entity.Hotel;
import com.company.hotel.exception.ResourceNotFoundException;
import com.company.hotel.repository.HotelRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class HotelserviceImpl implements HotelService {
    @Autowired
    private HotelRepository repository;

    @Override
    public Hotel create(Hotel hotel) {
        String uuid = UUID.randomUUID().toString();
        hotel.setId(uuid);
        System.out.println("uuid for :"+uuid);
        return repository.save(hotel);
    }

    @Override
    public List<Hotel> getAllHotel() {
        return repository.findAll();
    }

    @Override
    public Hotel getHotel(String hotelId) {
        return repository.findById(hotelId).orElseThrow(()->new ResourceNotFoundException());
    }




}
