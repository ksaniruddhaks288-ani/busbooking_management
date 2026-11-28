package com.example.busbooking;

import com.example.busbooking.entity.Route;
import com.example.busbooking.repository.RouteRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    private final RouteRepository routeRepository;

    public DataInitializer(RouteRepository routeRepository) {
        this.routeRepository = routeRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        routeRepository.deleteAll();

        // We save the city name in both source and destination, 
        // and the distance from Mumbai as a reference point.
        // farePerKm is constant for all.
        
        routeRepository.save(new Route("Mumbai", "Mumbai", 0, 5.0));
        routeRepository.save(new Route("Pune", "Pune", 150, 5.0));
        routeRepository.save(new Route("Nagpur", "Nagpur", 850, 5.0));
        routeRepository.save(new Route("Delhi", "Delhi", 1400, 5.0));
        routeRepository.save(new Route("Bangalore", "Bangalore", 980, 5.0));
        routeRepository.save(new Route("Jaipur", "Jaipur", 1150, 5.0));
        routeRepository.save(new Route("Goa", "Goa", 590, 5.0));
        routeRepository.save(new Route("Hyderabad", "Hyderabad", 700, 5.0));
        routeRepository.save(new Route("Chennai", "Chennai", 1330, 5.0));

        System.out.println("=================================================");
        System.out.println("City distance data added successfully!");
        System.out.println("=================================================");
    }
}