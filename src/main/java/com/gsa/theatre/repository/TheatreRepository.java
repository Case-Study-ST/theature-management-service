package com.gsa.theatre.repository;

import com.gsa.theatre.entity.Theatre;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TheatreRepository extends JpaRepository<Theatre, Long> {
    List<Theatre> findByCity(String city);

    List<Theatre> findByIdInAndCity(List<Long> ids, String city);
}
