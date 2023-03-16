package com.example.demoinitial.repository;

import com.example.demoinitial.domain.Address;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AddressRepository extends JpaRepository<Address, Long> {
}
