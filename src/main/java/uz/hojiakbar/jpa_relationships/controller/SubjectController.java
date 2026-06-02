package uz.hojiakbar.jpa_relationships.controller;


import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import uz.hojiakbar.jpa_relationships.dto.requst.SubjectRequestDto;

import uz.hojiakbar.jpa_relationships.dto.response.SubjectResponseDto;
import uz.hojiakbar.jpa_relationships.service.impl.SubjectService;

import java.util.List;

@RestController
@RequestMapping("/api/subject")
@RequiredArgsConstructor
public class SubjectController {
    private final SubjectService subjectService;


    @GetMapping
    public  ResponseEntity<List<SubjectResponseDto>> getAllSubjects() {
        return ResponseEntity.ok(subjectService.getAllSubjects());
    }


    @PostMapping
    public ResponseEntity<SubjectResponseDto> createSubject(@RequestBody SubjectRequestDto subject) {
        return  ResponseEntity.ok(subjectService.createSubject(subject).getBody());
    }


    @PutMapping("/{id}")
    public ResponseEntity<SubjectResponseDto> updateSubject(@PathVariable Long id, @RequestBody SubjectRequestDto subject) {
        return   ResponseEntity.ok(subjectService.updateSubject(id, subject).getBody());
    }


    @DeleteMapping("/{id}")
    public void deleteSubject(@PathVariable Long id) {
        subjectService.deleteSubject(id);

    }



}
