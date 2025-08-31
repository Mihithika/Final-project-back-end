package edu.icet.ecom.service;

import edu.icet.ecom.dto.ListingDTO;
import edu.icet.ecom.entity.Listing;
import edu.icet.ecom.repository.ListingRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ListingService {

    @Autowired
    ListingRepository listingRepository;

    public ListingDTO addListing(ListingDTO dto){
        Listing listing=new Listing();
        listing.setId(dto.getId());
        listing.setTitle(dto.getTitle());
        listing.setDescription(dto.getDescription());
        listing.setLocation(dto.getLocation());
        listing.setPrice(dto.getPrice());
        listing.setGender(dto.getGender());
        listing.setAvailability(dto.getAvailability());

        return listingRepository.save(listing).getDto();
    }

    public List<ListingDTO> getAllListings(String location){
        return listingRepository.findAll().stream().map(Listing::getDto).collect(Collectors.toList());
    }
}

