package com.example.demoinitial.repositories;

import com.example.demoinitial.domain.Address;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AddressRepository extends JpaRepository<Address, Long> {
}
