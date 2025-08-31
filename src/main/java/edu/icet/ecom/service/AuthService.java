package edu.icet.ecom.service;


import edu.icet.ecom.dto.UserDTO;
import edu.icet.ecom.entity.User;
import edu.icet.ecom.enums.UserRole;
import edu.icet.ecom.repository.UserRepository;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AuthService {

    @Autowired
    private UserRepository userRepository;


    @PostConstruct
    private void createAdminUser(){
        User optionalUser = userRepository.findByUserRole(UserRole.ADMIN);
        if(optionalUser == null){
            User user = new User();
            user.setName("Admin");
            user.setEmail("admin@gmail.com");
            user.setUsername("admin1");
            user.setUserRole(UserRole.ADMIN);
            user.setPassword("1234");

            userRepository.save(user);
            System.out.println("Admin User Created");
        }else {
            System.out.println("Admin user already exists");
        }

    }

    public UserDTO login(UserDTO userDTO){
        Optional<User> dbUser = userRepository.findByEmail(userDTO.getEmail());
        if (dbUser.isPresent() && userDTO.getPassword().equals(dbUser.get().getPassword())){
            return dbUser.get().getDto();
        }
        return null;

    }
}
