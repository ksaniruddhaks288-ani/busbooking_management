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
        // Clear existing routes
        routeRepository.deleteAll();

        // Save only the City Name and its Distance from a central point (e.g., Mumbai)
        routeRepository.save(new Route("Mumbai", 0));
        routeRepository.save(new Route("Pune", 150));
        routeRepository.save(new Route("Nagpur", 850));
        routeRepository.save(new Route("Delhi", 1400));
        routeRepository.save(new Route("Bangalore", 980));
        routeRepository.save(new Route("Jaipur", 1150));
        routeRepository.save(new Route("Goa", 590));
        routeRepository.save(new Route("Hyderabad", 700));
        routeRepository.save(new Route("Chennai", 1330));

        System.out.println("=================================================");
        System.out.println("City distance data added successfully!");
        System.out.println("=================================================");
    }
}