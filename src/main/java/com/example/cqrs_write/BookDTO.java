package com.example.cqrs_write;

import lombok.Data;

@Data
public class BookDTO {
    private String title;
    private String author;
    private String category;
    private Long bid;
    private int pages;
    private int price;
    private String published_date;
    private String description;
}
