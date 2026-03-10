package com.example.hotel.controller;

import com.example.hotel.dto.Hoteldto;
import com.example.hotel.model.Hotel;
import com.example.hotel.service.HotelService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api")
public class Hotelcontroller {
    private final HotelService hotelService;

    public Hotelcontroller(HotelService hotelService) {
        this.hotelService = hotelService;
    }

    @GetMapping("/hello")
    public String getmethod() {
        System.out.println("Demo");
        return "\"Hello, Swagger!\" ";
    }

    @GetMapping("/hotels")
    public List<Hoteldto> getHotels() {

        return hotelService.getAllHotels();
    }

    @PostMapping
    public void createHotel(@RequestBody Hoteldto hotel) {
        System.out.println(hotel.getName());
        hotelService.createHotel(hotel);
    }

    @PutMapping("/{id}")
    public Hotel updateHotel(@PathVariable Long id, @RequestBody Hoteldto hoteldto) {
        return hotelService.updateHotel(id, hoteldto);


    }

    @GetMapping("/{id}")
    public ResponseEntity<Hotel> getHotel(@PathVariable Long id) {

        return hotelService.getHotelById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/search")
    public List<Hotel> searchHotels(@RequestParam String location) {
        return hotelService.searchByLocation(location);
    }
}
