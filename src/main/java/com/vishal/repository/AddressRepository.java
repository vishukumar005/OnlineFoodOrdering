package com.vishal.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.vishal.model.Address;

public interface AddressRepository extends JpaRepository<Address, Long>{

}
