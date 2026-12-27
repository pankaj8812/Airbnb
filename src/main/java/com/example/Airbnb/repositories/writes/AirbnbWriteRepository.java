package com.example.Airbnb.repositories.writes;

import com.example.Airbnb.models.Airbnb;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AirbnbWriteRepository extends JpaRepository<Airbnb, Long> {
    Optional<Airbnb> findById(Long id);
}
