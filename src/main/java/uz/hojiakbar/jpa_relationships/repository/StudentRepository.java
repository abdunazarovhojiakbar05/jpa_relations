package uz.hojiakbar.jpa_relationships.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import uz.hojiakbar.jpa_relationships.entity.Student;
@Repository
public interface StudentRepository extends JpaRepository<Student,Long> {
}
