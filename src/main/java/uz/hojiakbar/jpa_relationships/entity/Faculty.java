package uz.hojiakbar.jpa_relationships.entity;


import jakarta.persistence.*;
import lombok.Data;


@Data
@Entity(name = "faculty")
@Table(uniqueConstraints = @UniqueConstraint(columnNames = {"name", "university_id"}))
public class Faculty {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @Column(nullable = false, unique = true)
    private String name;


    @OneToOne
    private University university;


}
