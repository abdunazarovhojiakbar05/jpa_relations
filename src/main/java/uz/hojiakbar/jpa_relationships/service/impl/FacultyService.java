package uz.hojiakbar.jpa_relationships.service.impl;

import org.springframework.stereotype.Service;
import uz.hojiakbar.jpa_relationships.dto.requst.FacultyRequestDto;
import uz.hojiakbar.jpa_relationships.entity.Faculty;
import uz.hojiakbar.jpa_relationships.service.FacultyServiceImpl;

import java.util.List;


@Service
public interface FacultyService {
    List<Faculty> findAll();

    String save(FacultyRequestDto faculty);

    String update(FacultyRequestDto faculty, Long id);

    String deleteById(Long id);
}
