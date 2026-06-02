package uz.hojiakbar.jpa_relationships.controller;


import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import uz.hojiakbar.jpa_relationships.dto.requst.FacultyRequestDto;
import uz.hojiakbar.jpa_relationships.entity.Faculty;
import uz.hojiakbar.jpa_relationships.service.impl.FacultyService;

import java.util.List;

@RestController
@RequestMapping("/api/faculty")
@RequiredArgsConstructor
public class FacultyController {
   private final FacultyService facultyService;


    @GetMapping
    public List<Faculty> findAll(){
        return facultyService.findAll();
    }

    @PostMapping
    public String save(@RequestBody FacultyRequestDto faculty){
        return facultyService.save(faculty);
    }


    @PutMapping("/{id}")
    public String update(@PathVariable Long id, @RequestBody FacultyRequestDto faculty){
        return facultyService.update(faculty, id);

    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id){
        return facultyService.deleteById(id);
    }


}
