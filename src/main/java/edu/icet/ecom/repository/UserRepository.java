package edu.icet.ecom.repository;

import edu.icet.ecom.entity.User;
import edu.icet.ecom.enums.UserRole;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User,Long> {
    User findByUserRole(UserRole userRole);

    Optional<User> findByEmail(String email);
}
