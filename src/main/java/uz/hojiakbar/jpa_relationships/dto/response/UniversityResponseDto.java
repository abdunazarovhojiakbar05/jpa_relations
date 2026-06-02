package uz.hojiakbar.jpa_relationships.dto.response;


 import jakarta.persistence.OneToOne;
 import lombok.AllArgsConstructor;
 import lombok.Builder;
 import lombok.Data;
 import lombok.NoArgsConstructor;
 import uz.hojiakbar.jpa_relationships.entity.Address;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UniversityResponseDto {

    private Long id;

    private String name;

     @OneToOne
    private Address address;
}
