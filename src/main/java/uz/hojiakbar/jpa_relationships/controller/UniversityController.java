package uz.hojiakbar.jpa_relationships.controller;


import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import uz.hojiakbar.jpa_relationships.dto.requst.UniversityRequestDto;
import uz.hojiakbar.jpa_relationships.dto.response.UniversityResponseDto;
import uz.hojiakbar.jpa_relationships.entity.University;
import uz.hojiakbar.jpa_relationships.service.impl.UniversityService;

import java.util.List;


@RestController
@RequestMapping("/api/university")
@RequiredArgsConstructor
public class UniversityController {

    private final UniversityService universityService;


    @GetMapping( "/all")
    public List<University> getAllUniversities(){
        return universityService.getAllUniversities();
    }


    @PostMapping( "/add")
    public String addUniversity(@RequestBody University university){
        return universityService.addUniversity(university);

    }

    @PutMapping("/update/{id}")
    public String updateUniversity(@RequestBody UniversityRequestDto universityRequestDto, @PathVariable Long id){
        return universityService.updateUniversity(universityRequestDto, id);
    }


    @DeleteMapping("/delete/{id}")
    public String deleteByIDe(@PathVariable Long id){
        return universityService.deleteByIDe(id);
    }



}
