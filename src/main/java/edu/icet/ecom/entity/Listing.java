package edu.icet.ecom.entity;


import edu.icet.ecom.dto.ListingDTO;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

import java.util.Date;

@Entity
@Data
public class Listing {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

private Long id;
private String title;
private String location;
private String description;
private Double price;
private String gender;
private String availability;

    public ListingDTO getDto(){
       ListingDTO dto = new ListingDTO();


        dto.setId(id);
        dto.setTitle(title);
        dto.setLocation(location);
        dto.setDescription(description);
        dto.setPrice(price);
        dto.setGender(gender);
        dto.setAvailability(availability);

        return dto;
    }
}


