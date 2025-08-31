package edu.icet.ecom.dto;

import edu.icet.ecom.enums.UserRole;
import lombok.Data;

@Data
public class UserDTO {
    private Long id;

    private  String name;

    private  String email;

    private String username;

    private String password;

    private UserRole userRole;

    private Long listingId;


}
