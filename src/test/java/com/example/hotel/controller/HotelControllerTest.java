package com.example.hotel.controller;

import com.example.hotel.dto.Hoteldto;
import com.example.hotel.model.Hotel;
import com.example.hotel.service.HotelService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;


import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;
import static org.mockito.Mockito.verifyNoMoreInteractions;


class HotelcontrollerTest {

    private HotelService hotelService;
    private Hotelcontroller hotelcontroller;

    @BeforeEach
    void setUp() {
        hotelService = Mockito.mock(HotelService.class);
        hotelcontroller = new Hotelcontroller(hotelService);
    }

    // --- helpers to create DTOs/entities without relying on constructors ---
    private static Hoteldto dto(long id, String name, String location) {
        Hoteldto d = new Hoteldto(); // assumes no-args + setters
        d.setId(id);
        d.setName(name);
//        d.setLocation(location);
        return d;
    }

    private static Hotel entity(long id, String name, String location) {
        Hotel h = new Hotel(); // assumes no-args + setters
        h.setId(id);
        h.setName(name);
//        h.setLocation(location);
        return h;
    }

    @Test
    void getmethod_returnsHelloSwagger() {
        String result = hotelcontroller.getmethod();
        assertThat(result).isEqualTo("\"Hello, Swagger!\" ");
        verifyNoInteractions(hotelService);
    }

    @Test
    void getHotels_returnsListFromService() {
        var hotels = List.of(
                dto(1L, "Taj", "Mumbai"),
                dto(2L, "Leela", "Bengaluru")
        );
        when(hotelService.getAllHotels()).thenReturn(hotels);

        var result = hotelcontroller.getHotels();

        assertEquals(2, result.size());
        assertThat(result.get(0).getName()).isEqualTo("Taj");

        verify(hotelService, times(1)).getAllHotels();
        verifyNoMoreInteractions(hotelService);
    }

    @Test
    void createHotel_callsServiceWithPayload() {
        var newHotel = dto(0L, "ITC Gardenia", "Bengaluru");

        hotelcontroller.createHotel(newHotel);

        verify(hotelService, times(1)).createHotel(newHotel);
        verifyNoMoreInteractions(hotelService);
    }

    @Test
    void updateHotel_callsServiceAndReturnsUpdatedEntity() {
        long id = 10L;
        var payload = dto(id, "Updated", "Delhi");
        var updated = entity(id, "Updated", "Delhi");

        when(hotelService.updateHotel(id, payload)).thenReturn(updated);

        var result = hotelcontroller.updateHotel(id, payload);

        assertThat(result).isNotNull();
        assertThat(result.getId()).isEqualTo(id);
        assertThat(result.getName()).isEqualTo("Updated");
        verify(hotelService, times(1)).updateHotel(id, payload);
        verifyNoMoreInteractions(hotelService);
    }

    @Test
    void getHotel_whenFound_returnsOkResponseEntity() {
        long id = 5L;
        var found = entity(id, "Oberoi", "Mumbai");
        when(hotelService.getHotelById(id)).thenReturn(Optional.of(found));

        var response = hotelcontroller.getHotel(id);

        assertThat(response.getStatusCode().value()).isEqualTo(200);
        assertThat(response.getBody()).isNotNull();
        assertThat(response.getBody().getName()).isEqualTo("Oberoi");
        verify(hotelService, times(1)).getHotelById(id);
        verifyNoMoreInteractions(hotelService);
    }

    @Test
    void getHotel_whenNotFound_returns404() {
        long id = 404L;
        when(hotelService.getHotelById(id)).thenReturn(Optional.empty());

        var response = hotelcontroller.getHotel(id);

        assertThat(response.getStatusCode().value()).isEqualTo(404);
        assertThat(response.getBody()).isNull();
        verify(hotelService, times(1)).getHotelById(id);
        verifyNoMoreInteractions(hotelService);
    }

    @Test
    void searchHotels_returnsListFromService() {
        String location = "Goa";
        var matches = List.of(
                entity(1L, "Marriott", "Goa"),
                entity(2L, "Novotel", "Goa")
        );
        when(hotelService.searchByLocation(location)).thenReturn(matches);

        var result = hotelcontroller.searchHotels(location);

        assertEquals(2,result.size());
//        assertThat(result.get(0).getLocation()).isEqualTo("Goa");
        verify(hotelService, times(1)).searchByLocation(location);
        verifyNoMoreInteractions(hotelService);
    }

}
