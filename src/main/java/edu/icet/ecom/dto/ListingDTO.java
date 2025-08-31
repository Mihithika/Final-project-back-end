package edu.icet.ecom.dto;

import lombok.Data;

@Data
public class ListingDTO {

    private Long id;
    private String title;
    private String location;
    private String description;
    private Double price;
    private String gender;
    private String availability;
    //private STATE state;
}
