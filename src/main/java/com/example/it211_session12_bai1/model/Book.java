package com.example.it211_session12_bai1.model;

import jakarta.persistence.Table;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name="books")
public class Book {
    private Long id;
    private String title;
    private String author;
    private Double price;
}
