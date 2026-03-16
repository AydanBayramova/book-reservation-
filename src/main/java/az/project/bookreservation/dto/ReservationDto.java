package az.project.bookreservation.dto;

import az.project.bookreservation.dao.entity.Book;
import az.project.bookreservation.dao.entity.User;
import az.project.bookreservation.enums.Status;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class ReservationDto {
    private Status status;
    private LocalDateTime createdAt;
    private Book book;
    private User user;
}
