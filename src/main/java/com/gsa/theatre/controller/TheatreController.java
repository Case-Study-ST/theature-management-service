package com.gsa.theatre.controller;

import com.gsa.theatre.dto.BulkCreateScreenRequest;
import com.gsa.theatre.dto.BulkSeatRequest;
import com.gsa.theatre.dto.CreateScreenRequest;
import com.gsa.theatre.dto.CreateTheatreRequest;
import com.gsa.theatre.dto.TheatreResponse;
import com.gsa.theatre.entity.Screen;
import com.gsa.theatre.entity.Theatre;
import com.gsa.theatre.service.TheatreService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/theatres")
@RequiredArgsConstructor
@Tag(name = "Theatre Management", description = "APIs for managing theatres, screens and seat layouts")
public class TheatreController {

    private final TheatreService theatreService;

    @Operation(summary = "Create a new theatre")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Theatre created successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid request", content = @Content)
    })
    @PostMapping
    public ResponseEntity<?> create(
            @Valid @RequestBody CreateTheatreRequest request) {

        return ResponseEntity.ok(theatreService.createTheatre(request));
    }


    @Operation(summary = "Create a screen for a theatre")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Screen created successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid request", content = @Content)
    })
    @PostMapping("/screens")
    public ResponseEntity<?> createScreen(
            @Valid @RequestBody CreateScreenRequest request) {

        return ResponseEntity.ok(theatreService.createScreen(request));
    }


    @Operation(summary = "Bulk add seat layout for a screen")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Seats added successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid request", content = @Content)
    })
    @PostMapping("/seats/bulk")
    public ResponseEntity<String> bulkSeats(
            @Valid @RequestBody BulkSeatRequest request) {

        theatreService.bulkAddSeats(request);
        return ResponseEntity.ok("Seats added successfully");
    }


    @Operation(summary = "Get theatre by ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Theatre found"),
            @ApiResponse(responseCode = "404", description = "Theatre not found", content = @Content)
    })
    @GetMapping("/{id}")
    public ResponseEntity<?> get(
            @Parameter(description = "Theatre ID", example = "1")
            @PathVariable Long id) {

        return ResponseEntity.ok(theatreService.getTheatre(id));
    }


    @Operation(summary = "Get theatres by city")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "List of theatres returned")
    })
    @GetMapping
    public ResponseEntity<List<Theatre>> getByCity(
            @Parameter(description = "City name", example = "Bangalore")
            @RequestParam String city) {

        return ResponseEntity.ok(theatreService.getByCity(city));
    }


    @Operation(summary = "Get theatres by list of IDs and city")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Filtered theatres returned"),
            @ApiResponse(responseCode = "400", description = "Invalid request", content = @Content)
    })
    @PostMapping("/bulk/by-city")
    public ResponseEntity<List<TheatreResponse>> getByIdsAndCity(
            @Parameter(description = "City name", example = "Bangalore")
            @RequestParam String city,
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = "List of Theatre IDs",
                    required = true
            )
            @RequestBody List<Long> ids) {

        return ResponseEntity.ok(
                theatreService.getByIdsAndCity(ids, city)
        );
    }

    @Operation(
            summary = "Bulk create screens",
            description = "Creates multiple screens for one or more theatres in a single request"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Screens created successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid request", content = @Content)
    })
    @PostMapping("/screens/bulk")
    public ResponseEntity<List<Screen>> bulkCreateScreens(
            @Valid @RequestBody BulkCreateScreenRequest request) {

        return ResponseEntity.ok(
                theatreService.bulkCreateScreens(request)
        );
    }
}
