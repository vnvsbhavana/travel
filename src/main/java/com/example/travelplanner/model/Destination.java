package com.example.travelplanner.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Destination {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String category;  // e.g., food, view, national_park
    private String description;
    private String imageUrl;
    private double ticketPrice;
    private double foodCost;
    private double travelCost;
}

