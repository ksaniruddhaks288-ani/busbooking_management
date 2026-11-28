package com.example.busbooking.repository;

import com.example.busbooking.entity.BusBooking;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface BusRepository extends JpaRepository<BusBooking, Integer> {

    List<BusBooking> findBySourceIgnoreCaseAndDestinationIgnoreCase(String source, String destination);
    List<BusBooking> findByTravelDate(LocalDate travelDate);
    List<BusBooking> findByPassengerNameIgnoreCase(String passengerName);
    
    // This fixes the error you had
    List<BusBooking> findByBusNumberAndTravelDate(String busNumber, LocalDate travelDate);
}