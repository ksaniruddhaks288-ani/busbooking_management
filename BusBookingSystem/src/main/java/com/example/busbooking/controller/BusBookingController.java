package com.example.busbooking.controller;

import com.example.busbooking.dto.BusBookingDTO;
import com.example.busbooking.entity.Route;
import com.example.busbooking.repository.RouteRepository;
import com.example.busbooking.service.BusBookingService;
import jakarta.validation.Valid;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/v1/bus-bookings")
public class BusBookingController {

    private final BusBookingService service;
    private final RouteRepository routeRepository; // Added this

    // Updated Constructor to include RouteRepository
    public BusBookingController(BusBookingService service, RouteRepository routeRepository) {
        this.service = service;
        this.routeRepository = routeRepository;
    }

    @PostMapping
    public ResponseEntity<BusBookingDTO> addBooking(@Valid @RequestBody BusBookingDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.addBooking(dto));
    }

    @GetMapping
    public ResponseEntity<List<BusBookingDTO>> getAllBookings() {
        return ResponseEntity.ok(service.getAllBookings());
    }

    @GetMapping("/{id}")
    public ResponseEntity<BusBookingDTO> getBookingById(@PathVariable Integer id) {
        return ResponseEntity.ok(service.getBookingById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<BusBookingDTO> updateBooking(
            @PathVariable Integer id, @Valid @RequestBody BusBookingDTO dto) {
        return ResponseEntity.ok(service.updateBooking(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> cancelBooking(@PathVariable Integer id) {
        service.cancelBooking(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/reports/route")
    public ResponseEntity<List<BusBookingDTO>> searchByRoute(
            @RequestParam String source, @RequestParam("dest") String destination) {
        return ResponseEntity.ok(service.searchByRoute(source, destination));
    }

    @GetMapping("/reports/date")
    public ResponseEntity<List<BusBookingDTO>> searchByTravelDate(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate travelDate) {
        return ResponseEntity.ok(service.searchByTravelDate(travelDate));
    }

    @GetMapping("/reports/passenger")
    public ResponseEntity<List<BusBookingDTO>> searchByPassenger(
            @RequestParam String passengerName) {
        return ResponseEntity.ok(service.searchByPassenger(passengerName));
    }

    // --- NEW ENDPOINT TO FETCH ROUTES ---
    @GetMapping("/routes")
    public ResponseEntity<List<Route>> getAllRoutes() {
        return ResponseEntity.ok(routeRepository.findAll());
    }
}