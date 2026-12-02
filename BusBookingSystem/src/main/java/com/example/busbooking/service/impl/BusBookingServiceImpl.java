package com.example.busbooking.service.impl;

import com.example.busbooking.dto.BusBookingDTO;
import com.example.busbooking.entity.BusBooking;
import com.example.busbooking.exception.DuplicateSeatException;
import com.example.busbooking.exception.ResourceNotFoundException;
import com.example.busbooking.repository.BusRepository;
import com.example.busbooking.service.BusBookingService;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class BusBookingServiceImpl implements BusBookingService {

    private final BusRepository busRepository;

    public BusBookingServiceImpl(BusRepository busRepository) {
        this.busRepository = busRepository;
    }

    @Override
    public BusBookingDTO addBooking(BusBookingDTO dto) {
        // Check if the seat is booked FOR THIS SPECIFIC BUS on the date
        List<BusBooking> existingBookings = busRepository.findByBusNumberAndTravelDate(dto.getBusNumber(), dto.getTravelDate());
        boolean exists = existingBookings.stream().anyMatch(b -> b.getSeatNumber().equals(dto.getSeatNumber()));
        
        if (exists) {
            throw new DuplicateSeatException("This seat is already booked for Bus " + dto.getBusNumber() + " on the selected travel date");
        }

        BusBooking booking = new BusBooking();
        BeanUtils.copyProperties(dto, booking);
        BusBooking savedBooking = busRepository.save(booking);
        
        return mapToDTO(savedBooking);
    }

    @Override
    public List<BusBookingDTO> getAllBookings() {
        return busRepository.findAll().stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public BusBookingDTO getBookingById(Integer id) {
        BusBooking booking = busRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Booking not found with id: " + id));
        return mapToDTO(booking);
    }

    @Override
    public BusBookingDTO updateBooking(Integer id, BusBookingDTO dto) {
        BusBooking existingBooking = busRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Booking not found with id: " + id));

        BeanUtils.copyProperties(dto, existingBooking, "bookingId");
        BusBooking updatedBooking = busRepository.save(existingBooking);
        
        return mapToDTO(updatedBooking);
    }

    @Override
    public void cancelBooking(Integer id) {
        if (!busRepository.existsById(id)) {
            throw new ResourceNotFoundException("Booking not found with id: " + id);
        }
        busRepository.deleteById(id);
    }

    @Override
    public List<BusBookingDTO> searchByRoute(String source, String destination) {
        return busRepository.findBySourceIgnoreCaseAndDestinationIgnoreCase(source, destination).stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public List<BusBookingDTO> searchByTravelDate(LocalDate travelDate) {
        return busRepository.findByTravelDate(travelDate).stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public List<BusBookingDTO> searchByPassenger(String passengerName) {
        return busRepository.findByPassengerNameIgnoreCase(passengerName).stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    private BusBookingDTO mapToDTO(BusBooking booking) {
        BusBookingDTO dto = new BusBookingDTO();
        BeanUtils.copyProperties(booking, dto);
        return dto;
    }
}