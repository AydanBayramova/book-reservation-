package az.project.bookreservation.service;

import az.project.bookreservation.dao.entity.Book;
import az.project.bookreservation.dao.entity.Reservation;
import az.project.bookreservation.dao.entity.User;
import az.project.bookreservation.exception.NotAvailableBook;
import az.project.bookreservation.exception.UserNotActive;
import az.project.bookreservation.dao.repository.BookRepository;
import az.project.bookreservation.dao.repository.ReservationRepository;
import az.project.bookreservation.dao.repository.UserRepository;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

import static az.project.bookreservation.enums.State.INACTIVE;
import static az.project.bookreservation.enums.Status.PENDING;

@Slf4j
@Service
@AllArgsConstructor
public class ReservationService {
    private final ReservationRepository reservationRepository;
    private final UserRepository userRepository;
    private final BookRepository bookRepository;


    @Transactional
    public void createReservation(Book book, User user) {
        log.info("Create reservation started for user {} and book {}", user.getUserId(), book.getId());
        if (user.getState().equals(INACTIVE)) {
            throw new UserNotActive("This profile not active");
        }
        if (book.getStockCount() <= 0) {
            throw new NotAvailableBook("Not available book");
        }
        if (user.getBook().size() >= 3) {
            throw new RuntimeException("You reached your max book count");
        }
        Reservation reservation = new Reservation();
        reservation.setUser(user);
        reservation.setBook(book);
        reservation.setStatus(PENDING);
        reservation.setCreatedAt(LocalDateTime.now());
        book.setStockCount(book.getStockCount() - 1);
        bookRepository.save(book);
        reservationRepository.save(reservation);
        log.info("Reservation created, reservation{}", reservation);
    }

    @Scheduled(fixedRate = 720000)
    public void deleteByStatusAndCreatedAtBefore() {
        log.info("Starting checking status and time");
        LocalDateTime localDateTime = LocalDateTime.now().minusHours(2);
        reservationRepository.deleteByStatusAndCreatedAtBefore(PENDING, localDateTime);
        log.info("deleted reservation");
    }
}
