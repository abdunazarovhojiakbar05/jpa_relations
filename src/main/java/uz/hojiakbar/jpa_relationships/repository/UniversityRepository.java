package uz.hojiakbar.jpa_relationships.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import uz.hojiakbar.jpa_relationships.entity.University;

@Repository
public interface UniversityRepository extends JpaRepository<University, Long> {

    boolean findAllById(Long id);
}
