package com.example.coded.repository;

import com.example.coded.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmail(String self);


    @Query("SELECT u FROM User u WHERE u.id = :userId")
    Optional<User> findByUserId(@Param("userId") long userId);

    boolean existsByEmail(String self);

    @Query(value = "SELECT * FROM public.\"user\" WHERE \"user_type\" = :userType", nativeQuery = true)

    List<User> findByUserType(@Param("userType") String userType);


}
