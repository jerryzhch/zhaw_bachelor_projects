package com.example.demoinitial.repositories;
import com.example.demoinitial.domain.Phone;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
@Repository
public interface PhoneRepository extends JpaRepository<Phone, Long> {
}