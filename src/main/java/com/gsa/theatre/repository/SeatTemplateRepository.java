package com.gsa.theatre.repository;

import com.gsa.theatre.entity.SeatTemplate;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SeatTemplateRepository extends JpaRepository<SeatTemplate, Long> {
    List<SeatTemplate> findByScreenId(Long screenId);
}
