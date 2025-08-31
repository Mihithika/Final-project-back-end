package edu.icet.ecom.service;

import edu.icet.ecom.dto.ListingDTO;
import edu.icet.ecom.dto.UserDTO;
import edu.icet.ecom.entity.Listing;
import edu.icet.ecom.entity.User;
import edu.icet.ecom.repository.ListingRepository;
import edu.icet.ecom.repository.UserRepository;
import jakarta.persistence.EntityExistsException;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class AdminService {

    @Autowired
    UserRepository userRepository;

    @Autowired
    ListingRepository listingRepository;

    public UserDTO createUser(UserDTO dto){
        boolean exists = userRepository.findByEmail(dto.getEmail()).isPresent();
        if (exists){
            throw new EntityExistsException("User already exists");
        }
        Optional<Listing> optionalProject = listingRepository.findById(dto.getListingId());
        if (optionalProject.isPresent()){
            User user = new User();
            user.setUserRole(dto.getUserRole());
            user.setPassword(dto.getPassword());
            user.setUsername(dto.getUsername());
            user.setEmail(dto.getEmail());
            user.setName(dto.getName());
            user.setListing(optionalProject.get());
            User userCreated = userRepository.save(user);
            return userCreated.getDto();
        }
        throw new EntityNotFoundException("Listing Not Found");
    }

    public void deleteUser(Long id) {userRepository.deleteById(id);
    }

    public void updateUser(UserDTO userDTO) {

    }

    public UserDTO findById(Long id) {

        return null;
    }

    public List<UserDTO> getAllUsers(){
        return userRepository.findAll().stream().map(User::getDto).collect(Collectors.toList());
    }

    public List<ListingDTO> getAllListings(){
        return listingRepository.findAll().stream().map(Listing::getDto).collect(Collectors.toList());
    }
}
