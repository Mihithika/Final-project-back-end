package edu.icet.ecom.entity;

import edu.icet.ecom.dto.UserDTO;
import edu.icet.ecom.enums.UserRole;
import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    private  String name;

    private  String email;

    private String username;

    private String password;

    private UserRole userRole;

    @ManyToOne
    Listing listing;

    public UserDTO getDto(){
        UserDTO dto =  new UserDTO();

        dto.setId(id);
        dto.setName(name);
        dto.setUserRole(userRole);
        dto.setEmail(email);
        dto.setUsername(username);


        if(listing != null){
            dto.setListingId(listing.getId());

        }

        return dto;

    }
}
