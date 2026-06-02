package uz.hojiakbar.jpa_relationships.controller;


import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import uz.hojiakbar.jpa_relationships.dto.requst.GroupRequestDto;
import uz.hojiakbar.jpa_relationships.entity.Group;
import uz.hojiakbar.jpa_relationships.service.impl.GroupService;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/group")
public class GroupController {

    private final GroupService groupService;

    @GetMapping("/byUniversityId/{universityId}")
    public List<Group> findByUniversityId(@PathVariable Long universityId) {
        return groupService.findAllByFaculty_UniversityId(universityId);
    }

    @PostMapping("/post/{facultyId}")
    public String findByFacultyId(@PathVariable Long facultyId, @RequestBody GroupRequestDto dto) {
        return groupService.save(dto, facultyId);
    }






}
