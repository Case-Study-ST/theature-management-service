package com.gsa.theatre.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@Schema(description = "Bulk request to create multiple screens for a theatre")
public class BulkCreateScreenRequest {

    @NotEmpty
    @Valid
    @Schema(description = "List of screen creation requests")
    private List<CreateScreenRequest> screens;
}

