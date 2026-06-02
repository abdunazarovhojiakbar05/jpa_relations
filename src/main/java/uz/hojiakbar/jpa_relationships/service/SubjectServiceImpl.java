package uz.hojiakbar.jpa_relationships.service;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import uz.hojiakbar.jpa_relationships.dto.requst.SubjectRequestDto;
import uz.hojiakbar.jpa_relationships.dto.response.SubjectResponseDto;
import uz.hojiakbar.jpa_relationships.entity.Subject;
import uz.hojiakbar.jpa_relationships.repository.SubjectRepository;
import uz.hojiakbar.jpa_relationships.service.impl.SubjectService;

import java.util.List;


@Service
@RequiredArgsConstructor
public class SubjectServiceImpl implements SubjectService {

    private final SubjectRepository subjectRepository;

    @Override
    public List<SubjectResponseDto> getAllSubjects() {
        return subjectRepository.findAll().stream()
                .map(subject -> new SubjectResponseDto(subject.getId(), subject.getName()))
                .toList();
    }

    @Override
    public ResponseEntity<SubjectResponseDto>  createSubject(SubjectRequestDto subject) {

        if(subjectRepository.existsByName(subject.getName())){
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }


        Subject subject1 = new Subject();
        subject1.setName(subject.getName());
        subjectRepository.save(subject1);

        return ResponseEntity.ok(new SubjectResponseDto(subject1.getId(), subject1.getName()));
    }

    @Override
    public ResponseEntity<SubjectResponseDto>  updateSubject(Long id, SubjectRequestDto subject) {
        var subject1 = subjectRepository.findById(id).orElseThrow();
        subject1.setName(subject.getName());
        subjectRepository.save(subject1);
        return ResponseEntity.ok(new SubjectResponseDto(subject1.getId(), subject1.getName()))  ;
    }

    @Override
    public void deleteSubject(Long id) {

        subjectRepository.deleteById(id);

    }
}
