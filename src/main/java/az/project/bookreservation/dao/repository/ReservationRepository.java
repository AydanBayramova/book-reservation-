package az.project.bookreservation.dao.repository;

import az.project.bookreservation.dao.entity.Reservation;
import az.project.bookreservation.enums.Status;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;

public interface ReservationRepository extends JpaRepository<Reservation, Long> {
    void deleteByStatusAndCreatedAtBefore(Status status, LocalDateTime time);
}
