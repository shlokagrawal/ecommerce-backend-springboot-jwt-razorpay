package com.shlok.ecommercebackendproject.repository;

import com.shlok.ecommercebackendproject.model.Address;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AddressRepository extends JpaRepository<Address, Long> {
}