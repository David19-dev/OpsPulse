
package com.opspulse.user.repository;

import com.opspulse.user.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

/*
    Spring Data JPA repositories allow us to query the database without writing SQL for every operation.
*/

public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByEmail(String email);

    boolean existsByEmail(String email);
}
