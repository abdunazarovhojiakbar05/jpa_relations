package uz.hojiakbar.jpa_relationships.service.impl;

import uz.hojiakbar.jpa_relationships.dto.requst.GroupRequestDto;
import uz.hojiakbar.jpa_relationships.entity.Group;

import java.util.List;

public interface GroupService {
    List<Group> findAllByFaculty_UniversityId(Long universityId);

    String save(GroupRequestDto dto, Long facultyId);
}
