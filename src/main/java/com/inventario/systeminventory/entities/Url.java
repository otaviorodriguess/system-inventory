package com.inventario.systeminventory.entities;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Url {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String originalUrl; // A URL zona (ex: https://google.com/search?q=...)
    private String shortCode;   // O código (ex: "google")
}