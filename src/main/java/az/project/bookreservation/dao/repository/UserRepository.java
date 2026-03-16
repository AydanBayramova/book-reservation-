package az.project.bookreservation.dao.repository;

import az.project.bookreservation.dao.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User,Long> {
}
