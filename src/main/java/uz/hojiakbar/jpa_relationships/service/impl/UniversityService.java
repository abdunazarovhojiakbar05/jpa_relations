package uz.hojiakbar.jpa_relationships.service.impl;

import uz.hojiakbar.jpa_relationships.dto.requst.UniversityRequestDto;
import uz.hojiakbar.jpa_relationships.dto.response.UniversityResponseDto;
import uz.hojiakbar.jpa_relationships.entity.University;

import java.util.List;

public interface UniversityService  {

    List<University> getAllUniversities();

   String addUniversity(University university);

    String updateUniversity(UniversityRequestDto universityRequestDto, Long id);

    String deleteByIDe(Long id);
}
