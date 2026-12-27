package com.example.Airbnb.repositories.writes;

import com.example.Airbnb.models.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserWriteRepository extends JpaRepository<User, Long> {
}
