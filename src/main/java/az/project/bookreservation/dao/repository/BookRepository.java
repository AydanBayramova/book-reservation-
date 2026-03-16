package az.project.bookreservation.dao.repository;

import az.project.bookreservation.dao.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookRepository extends JpaRepository<Book,Long> {
}
