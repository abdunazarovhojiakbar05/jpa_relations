package uz.hojiakbar.jpa_relationships.dto.requst;


import jakarta.persistence.OneToOne;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import uz.hojiakbar.jpa_relationships.entity.Address;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UniversityRequestDto {

    private String name;
    @OneToOne
    private Address address;
}
