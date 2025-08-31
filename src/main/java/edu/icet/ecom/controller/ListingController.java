package edu.icet.ecom.controller;

import edu.icet.ecom.dto.ListingDTO;
import edu.icet.ecom.service.ListingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/listing")
@CrossOrigin(origins="*")
public class ListingController {

    @Autowired
    ListingService listingService;

    @PostMapping("/add")
    public ResponseEntity<?> addListing(@RequestBody ListingDTO dto){
        try{
            return ResponseEntity.ok(listingService.addListing(dto));
        }catch (Exception e){
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
        }
    }
//    @GetMapping("/all/{location}")
//    public ResponseEntity<?> getAllListings(@RequestBody String location){
//        try {
//            return ResponseEntity.ok(listingService.getAllListings(location));
//        }catch (Exception e){
//            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
//        }
//    }
}
