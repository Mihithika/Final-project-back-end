package edu.icet.ecom.controller;


import edu.icet.ecom.dto.UserDTO;
import edu.icet.ecom.service.AdminService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin")
@CrossOrigin(origins="*")
public class AdminController {

    @Autowired
    AdminService adminService;

    @PostMapping("/create-user")
    public ResponseEntity<?> signUpUser(@RequestBody UserDTO userDTO){
        try {
            UserDTO createUser = adminService.createUser(userDTO);
            return new ResponseEntity<>(createUser, HttpStatus.OK);

        } catch (Exception e) {
            return new ResponseEntity<>(e.getMessage(),HttpStatus.NOT_ACCEPTABLE);

        } catch (Throwable e) {
            return new ResponseEntity<>("User Not created,come again later",HttpStatus.NOT_ACCEPTABLE);
        }



    }

    @DeleteMapping("/{id}")
    public void deleteUser(@PathVariable Long id){
        System.out.println(id);
        adminService.deleteUser(id);
    }

    @PutMapping
    public void updateUser( @RequestBody UserDTO userDTO){
        adminService.updateUser(userDTO);
    }

    @GetMapping("/{id}")
    public UserDTO findById(@PathVariable Long id){
        System.out.println(id);
        return adminService.findById(id);
    }

    @GetMapping("/all")
    public ResponseEntity<?> getAllUsers(){
        try {
            return ResponseEntity.ok(adminService.getAllUsers());
        }catch (Exception e){
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
        }
    }

    @GetMapping("/all-listings")
    public ResponseEntity<?> getAllListings(){
        try {
            return ResponseEntity.ok(adminService.getAllListings());
        }catch (Exception e){
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
        }
    }
}
