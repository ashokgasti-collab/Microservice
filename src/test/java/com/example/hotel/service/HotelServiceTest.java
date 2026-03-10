package com.example.hotel.service;

import com.example.hotel.Repository.HotelRepository;
import com.example.hotel.dto.Hoteldto;
import com.example.hotel.model.Hotel;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;


import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class HotelServiceTest {

    @Mock
    private HotelRepository hotelRepository;

    @InjectMocks
    private HotelService hotelService;

    private Hoteldto hotel;

    @BeforeEach
    void setup() {
        hotel = new Hoteldto();
        hotel.setId(1L);
        hotel.setName("Taj");

    }
    @Test
    void createHotel_success() {

        ArgumentCaptor<Hotel> captor = ArgumentCaptor.forClass(Hotel.class);

        hotelService.createHotel(hotel);

        verify(hotelRepository).save(captor.capture());
        assertEquals("Taj", captor.getValue().getName());
    }

    @Test
    void getHotelById_success() {
    Hotel h=new Hotel();
        h.setId(1L);
        h.setName("Taj");
        when(hotelRepository.findById(1L))
                .thenReturn(Optional.of(h));

      Optional<Hotel>   result = hotelService.getHotelById(1L);

        assertEquals(1L, result.get().getId());
        assertEquals("Taj", result.get().getName());
    }



    @Test
    void getAllHotels_success() {
        Hotel h1=new Hotel();
        h1.setId(1L);
        h1.setName("Taj Hotel");
        Hotel h2=new Hotel();
        h2.setId(2L);
        h2.setName("Taj");
        when(hotelRepository.findAll()).thenReturn(List.of(h1,h2));

        List<Hoteldto> hotels = hotelService.getAllHotels();

        assertEquals(2, hotels.size());
        assertEquals("Taj Hotel", hotels.get(0).getName());
        assertEquals("Taj",hotels.get(1).getName());
    }
}

