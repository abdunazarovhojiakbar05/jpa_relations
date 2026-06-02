package uz.hojiakbar.jpa_relationships.service;


import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import uz.hojiakbar.jpa_relationships.dto.requst.UniversityRequestDto;
import uz.hojiakbar.jpa_relationships.entity.Address;
import uz.hojiakbar.jpa_relationships.entity.University;
import uz.hojiakbar.jpa_relationships.repository.AddressRepository;
import uz.hojiakbar.jpa_relationships.repository.UniversityRepository;
import uz.hojiakbar.jpa_relationships.service.impl.UniversityService;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UniversityServiceImpl implements UniversityService {

    private final UniversityRepository universityRepository;
    private final AddressRepository addressRepository;

    @Override
    public List<University> getAllUniversities() {
        return universityRepository.findAll();
    }

    @Override
    public String addUniversity(University university) {
        University university1 = new University();
        university1.setName(university.getName());

        Address address = new Address();
        address.setCity(university.getAddress().getCity());
        address.setDistrict(university.getAddress().getDistrict());
        address.setStreet(university.getAddress().getStreet());
        addressRepository.save(address);

        university1.setAddress(address);

        universityRepository.save(university1);

        return "salqandi";
    }

    @Override
    public String updateUniversity(UniversityRequestDto universityRequestDto, Long id) {

        University university = universityRepository.findById(id).get();
        if (university != null) {
            university.setName(universityRequestDto.getName());

            Address address = university.getAddress();
            address.setCity(universityRequestDto.getAddress().getCity());
            address.setDistrict(  universityRequestDto.getAddress().getDistrict() );
            address.setStreet(universityRequestDto.getAddress().getStreet() );

            addressRepository.save(address);
            universityRepository.save(university);
            return "user updated!";
        }
        return "user not found!";

    }

    @Override
    public String deleteByIDe(Long id) {
            universityRepository.deleteById(id);
            return "user deleted!";

    }


}
