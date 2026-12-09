package com.emad_magdy_store;

import com.emad_magdy_store.entities.User;
import org.springframework.data.repository.CrudRepository;

public interface UserRepository extends CrudRepository<User, Long> {
}
