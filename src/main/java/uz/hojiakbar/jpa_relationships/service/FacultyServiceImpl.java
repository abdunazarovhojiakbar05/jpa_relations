package uz.hojiakbar.jpa_relationships.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import uz.hojiakbar.jpa_relationships.dto.requst.FacultyRequestDto;
import uz.hojiakbar.jpa_relationships.entity.Faculty;
import uz.hojiakbar.jpa_relationships.entity.University;
import uz.hojiakbar.jpa_relationships.repository.FacultyRepository;
import uz.hojiakbar.jpa_relationships.repository.UniversityRepository;
import uz.hojiakbar.jpa_relationships.service.impl.FacultyService;

import java.util.List;
import java.util.Optional;


@Service
@RequiredArgsConstructor
public class FacultyServiceImpl implements FacultyService {

    private final FacultyRepository facultyRepository;
    private final UniversityRepository universityRepository;

    @Override
    public List<Faculty> findAll() {
        return  facultyRepository.findAll();
    }

    @Override
    public String save(FacultyRequestDto faculty) {

        Faculty faculty1 = new Faculty();
        faculty1.setName(faculty.getName());

        final var university = universityRepository.findById(faculty.getUniversityId());

        if (university.isEmpty()) {
            return " university not found";
        }

        faculty1.setUniversity(university.get());
        facultyRepository.save(faculty1);
      return "faculty saved !";
    }

    @Override
    public String update(FacultyRequestDto faculty, Long id) {
        return "";
    }

    @Override
    public String deleteById(Long id) {
        return "";
    }
}
