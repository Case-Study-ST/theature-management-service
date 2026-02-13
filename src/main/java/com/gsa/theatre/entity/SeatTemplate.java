package com.gsa.theatre.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import jakarta.persistence.Id;

@Entity
@Table(name = "seat_template")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SeatTemplate {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Long screenId;

    @Column(nullable = false)
    private String rowName;

    @Column(nullable = false)
    private String seatNumber;

    @Column(nullable = false)
    private String seatType;
}
