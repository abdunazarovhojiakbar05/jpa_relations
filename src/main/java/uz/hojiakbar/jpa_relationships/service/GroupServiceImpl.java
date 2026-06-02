package uz.hojiakbar.jpa_relationships.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import uz.hojiakbar.jpa_relationships.dto.requst.GroupRequestDto;
import uz.hojiakbar.jpa_relationships.entity.Group;
import uz.hojiakbar.jpa_relationships.repository.FacultyRepository;
import uz.hojiakbar.jpa_relationships.repository.GroupRepository;
import uz.hojiakbar.jpa_relationships.service.impl.GroupService;

import java.util.List;


@Service
@RequiredArgsConstructor
public class GroupServiceImpl implements GroupService {

    private final GroupRepository groupRepository;
    private final FacultyRepository facultyRepository;

    @Override
    public List<Group> findAllByFaculty_UniversityId(Long universityId) {
        return groupRepository.findAllByFaculty_UniversityId(universityId);
    }

    @Override
    public String save(GroupRequestDto dto, Long facultyId) {

        var faculty = facultyRepository.findById(facultyId);

        if (!faculty.isPresent()) {
            return "faculty not found";
        }

        Group group = new Group();
        group.setName(dto.getName());

        group.setFaculty(faculty.get());
        groupRepository.save(group);

        return "group saved successfully";
    }
}
