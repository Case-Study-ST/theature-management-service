package com.gsa.theatre.dto;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class BulkSeatRequest {

    @NotNull
    private Long screenId;

    @NotEmpty
    private List<SeatDTO> seats;
}
