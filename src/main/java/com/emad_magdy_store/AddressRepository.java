package com.emad_magdy_store;

import com.emad_magdy_store.entities.Address;
import org.springframework.data.repository.CrudRepository;

public interface AddressRepository extends CrudRepository<Address, Long> {
}