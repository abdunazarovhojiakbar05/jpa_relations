package uz.hojiakbar.jpa_relationships.service.impl;

import org.springframework.http.ResponseEntity;
import uz.hojiakbar.jpa_relationships.dto.requst.SubjectRequestDto;
import uz.hojiakbar.jpa_relationships.dto.response.SubjectResponseDto;

import java.util.List;

public interface SubjectService  {
    List< SubjectResponseDto> getAllSubjects();

    ResponseEntity<SubjectResponseDto>  createSubject(SubjectRequestDto subject);

    ResponseEntity<SubjectResponseDto>  updateSubject(Long id, SubjectRequestDto subject);

    void deleteSubject(Long id);
}
