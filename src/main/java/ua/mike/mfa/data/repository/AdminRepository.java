package ua.mike.mfa.data.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ua.mike.mfa.data.entities.Admin;

import java.util.Optional;

public interface AdminRepository extends JpaRepository<Admin, Long> {

    Optional<Admin> findByEmail(String email);

    boolean existsByEmail(String email);
}