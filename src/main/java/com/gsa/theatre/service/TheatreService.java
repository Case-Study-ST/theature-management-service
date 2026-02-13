package com.gsa.theatre.service;

import com.gsa.theatre.dto.BulkCreateScreenRequest;
import com.gsa.theatre.dto.BulkSeatRequest;
import com.gsa.theatre.dto.CreateScreenRequest;
import com.gsa.theatre.dto.CreateTheatreRequest;
import com.gsa.theatre.dto.TheatreResponse;
import com.gsa.theatre.entity.Screen;
import com.gsa.theatre.entity.SeatTemplate;
import com.gsa.theatre.entity.Theatre;
import com.gsa.theatre.repository.ScreenRepository;
import com.gsa.theatre.repository.SeatTemplateRepository;
import com.gsa.theatre.repository.TheatreRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TheatreService {

    private final TheatreRepository theatreRepository;
    private final ScreenRepository screenRepository;
    private final SeatTemplateRepository seatRepository;

    public Theatre createTheatre(CreateTheatreRequest request) {
        Theatre theatre = Theatre.builder()
                .name(request.getName())
                .city(request.getCity())
                .build();

        return theatreRepository.save(theatre);
    }

    public Screen createScreen(CreateScreenRequest request) {

        if (!theatreRepository.existsById(request.getTheatreId())) {
            throw new RuntimeException("Theatre not found");
        }

        Screen screen = Screen.builder()
                .theatreId(request.getTheatreId())
                .name(request.getName())
                .build();

        return screenRepository.save(screen);
    }

    @Transactional
    public void bulkAddSeats(BulkSeatRequest request) {

        if (!screenRepository.existsById(request.getScreenId())) {
            throw new RuntimeException("Screen not found");
        }

        List<SeatTemplate> seats = request.getSeats().stream()
                .map(seat -> SeatTemplate.builder()
                        .screenId(request.getScreenId())
                        .rowName(seat.getRowName())
                        .seatNumber(seat.getSeatNumber())
                        .seatType(seat.getSeatType())
                        .build())
                .toList();

        seatRepository.saveAll(seats);
    }

    public Theatre getTheatre(Long id) {
        return theatreRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Theatre not found"));
    }

    public List<Theatre> getByCity(String city) {
        return theatreRepository.findByCity(city);
    }

    public List<TheatreResponse> getByIdsAndCity(
            List<Long> ids,
            String city) {

        return theatreRepository
                .findByIdInAndCity(ids, city)
                .stream()
                .map(t -> TheatreResponse.builder()
                        .id(t.getId())
                        .name(t.getName())
                        .city(t.getCity())
                        .build())
                .toList();
    }

    @Transactional
    public List<Screen> bulkCreateScreens(BulkCreateScreenRequest request) {

        List<CreateScreenRequest> requests = request.getScreens();

        if (requests.isEmpty()) {
            throw new IllegalArgumentException("Screen list cannot be empty");
        }

        // Validate theatre existence for all requests
        requests.forEach(r -> {
            if (!theatreRepository.existsById(r.getTheatreId())) {
                throw new RuntimeException(
                        "Theatre not found with id: " + r.getTheatreId()
                );
            }
        });

        List<Screen> screens = requests.stream()
                .map(r -> Screen.builder()
                        .theatreId(r.getTheatreId())
                        .name(r.getName())
                        .build())
                .toList();

        return screenRepository.saveAll(screens);
    }
}
