package uz.hojiakbar.jpa_relationships.dto.requst;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class GroupRequestDto {

    private String name;
    private Long facultyId;
}

