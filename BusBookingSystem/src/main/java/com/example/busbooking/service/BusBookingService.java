package com.example.busbooking.service;

import com.example.busbooking.dto.BusBookingDTO;
import java.time.LocalDate;
import java.util.List;

public interface BusBookingService {
    BusBookingDTO addBooking(BusBookingDTO dto);
    List<BusBookingDTO> getAllBookings();
    BusBookingDTO getBookingById(Integer id);
    BusBookingDTO updateBooking(Integer id, BusBookingDTO dto);
    void cancelBooking(Integer id);
    List<BusBookingDTO> searchByRoute(String source, String destination);
    List<BusBookingDTO> searchByTravelDate(LocalDate travelDate);
    List<BusBookingDTO> searchByPassenger(String passengerName);
}
