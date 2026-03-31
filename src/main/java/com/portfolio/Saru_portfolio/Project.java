package com.portfolio.Saru_portfolio;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "projects")
@Data // If you use Lombok, otherwise generate Getters and Setters manually
public class Project {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Column(name = "image_url")
    private String imageUrl;
}