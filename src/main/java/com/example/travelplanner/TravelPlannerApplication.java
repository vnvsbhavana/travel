package com.example.travelplanner;

import com.example.travelplanner.model.Destination;
import com.example.travelplanner.repository.DestinationRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class TravelPlannerApplication {

    public static void main(String[] args) {
        SpringApplication.run(TravelPlannerApplication.class, args);
        SpringApplication.run(TravelPlannerApplication.class, args);
    }

    @Bean
    public CommandLineRunner initData(DestinationRepository repo) {
        return args -> {
            repo.save(new Destination(null, "New York City", "city", "Big Apple with skyline views", "https://image.url/nyc.jpg", 0, 50, 100));
            repo.save(new Destination(null, "Yosemite", "national_park", "Scenic cliffs and waterfalls", "https://image.url/yosemite.jpg", 35, 40, 60));
            repo.save(new Destination(null, "New Orleans", "food", "Creole cuisine capital", "https://image.url/nola.jpg", 0, 60, 80));
        };
    }
}
