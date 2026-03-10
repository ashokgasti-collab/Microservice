package com.example.hotel.service;

import com.example.hotel.Repository.HotelRepository;
import com.example.hotel.dto.Hoteldto;
import com.example.hotel.model.Hotel;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class HotelService {
    private final HotelRepository hotelRepository;

    public HotelService(HotelRepository hotelRepository) {
        this.hotelRepository = hotelRepository;
    }

    public List<Hoteldto> getAllHotels() {
        List<Hotel> h = hotelRepository.findAll();
        return h.stream().map(e->mapToDto(e)).collect(Collectors.toList());
    }

    private Hoteldto mapToDto(Hotel e) {
        Hoteldto h= new Hoteldto();
        h.setId(e.getId());
        h.setName(e.getName());
        return h;
    }

    public void createHotel(Hoteldto hotel) {

      // Hotel h= mapToEntity(hotel);
        Hotel h= new Hotel();
        h.setName(hotel.getName());
        hotelRepository.save(h);
    }

    private Hotel mapToEntity(Hoteldto hotel) {
        Hotel h=new Hotel();
        h.setId(hotel.getId());
        h.setName(hotel.getName());
        return h;
    }

    public Hotel updateHotel(Long id, Hoteldto hoteldto) {

        Hotel hotel = hotelRepository.findById(id).orElseThrow(() -> new RuntimeException("hotel not found with id " + id));
         hotel.setName(hoteldto.getName());
         hotelRepository.save(hotel);
        return hotel;
    }

    public Optional<Hotel>  getHotelById(Long id) {
        return hotelRepository.findById(id);
    }

    public List<Hotel> searchByLocation(String location) {
        return List.of();
    }
}
