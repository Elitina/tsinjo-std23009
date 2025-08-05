package com.example.demo.repository;

import com.example.demo.model.Beneficiary;
import com.example.demo.model.Help;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface HelpRepository extends JpaRepository<Help, Long> {

    @Query("SELECT h FROM Help h JOIN FETCH h.beneficiary JOIN FETCH h.payment ORDER BY h.createdAt DESC")
    List<Help> findAllWithDetailsOrderByCreatedAtDesc();
}
