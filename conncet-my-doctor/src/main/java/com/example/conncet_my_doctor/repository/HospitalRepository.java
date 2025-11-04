package com.example.conncet_my_doctor.repository;

import com.example.conncet_my_doctor.model.Hospital;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;

@Repository
public interface HospitalRepository extends JpaRepository<Hospital, Integer> {

    @Query("SELECT h FROM Hospital h WHERE LOWER(h.hospitalName) LIKE LOWER(CONCAT('%', :name, '%'))")
    List<Hospital> searchByName(String name);

    @Query("SELECT h FROM Hospital h WHERE (:city IS NULL OR LOWER(h.location) = LOWER(:city)) " +
            "AND (:type IS NULL OR LOWER(h.hospitalType) = LOWER(:type))")
    List<Hospital> filterByCityAndType(String city, String type);

    @Query("SELECT h FROM Hospital h WHERE h.rating >= :minRating")
    List<Hospital> findByRatingGreaterThanEqual(BigDecimal minRating);

    @Query("SELECT h FROM Hospital h WHERE CAST(h.yearEstablished AS int) >= :year")
    List<Hospital> findByEstablishedAfter(Integer year);
}

