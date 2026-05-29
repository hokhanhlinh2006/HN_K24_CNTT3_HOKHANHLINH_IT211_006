package com.example.hackathon.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import com.example.hackathon.entity.Hotwheel;

@Repository
public interface HotwheelRepository extends JpaRepository<Hotwheel, Long> {

    Page<Hotwheel> findByKeyword(@Param("keyword") String keyword, Pageable pageable);

    java.util.Optional<Hotwheel> findActiveById(@Param("id") Long id);
}
