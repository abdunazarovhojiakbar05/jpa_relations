package uz.hojiakbar.jpa_relationships.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import uz.hojiakbar.jpa_relationships.entity.Group;

import java.util.List;


@Repository
public interface GroupRepository extends JpaRepository<Group,Long> {

    List<Group> findAllByFaculty_UniversityId(Long id);

    Long id(Long id);
}
