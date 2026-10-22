package com.example.RoweryTest.Repository;

import com.example.RoweryTest.Modele.ModelUser;
import org.springframework.data.repository.CrudRepository;

import java.util.Optional;

public interface UserRepository extends CrudRepository<ModelUser, Long> {
    Optional<ModelUser> findUserByUsernameEqualsIgnoreCase(String username);
    Optional<ModelUser> findUserByEmailEqualsIgnoreCase (String email);
    Optional<ModelUser> findUserByUserNumberEqualsIgnoreCase(String userNumber);

}