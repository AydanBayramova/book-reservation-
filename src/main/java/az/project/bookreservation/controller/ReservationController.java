package az.project.bookreservation.controller;

import az.project.bookreservation.dao.entity.Book;
import az.project.bookreservation.dao.entity.User;
import az.project.bookreservation.service.ReservationService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/reservation")
@RequiredArgsConstructor
public class ReservationController {
    private final ReservationService reservationService;

    @PostMapping
    public void create(@RequestParam User user, @RequestParam Book book) {
        reservationService.createReservation(book, user);
    }
}
