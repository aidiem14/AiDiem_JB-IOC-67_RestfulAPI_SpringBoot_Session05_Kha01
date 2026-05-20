package stringbootrestapi.coursemanagement.model.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Table(name = "instructors")
@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder

public class Instructor {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "instructor_id")
    private Long id;

    @Column(name = "instructor_name", length = 100,  nullable = false)
    private String name;

    @Column(name = "instructor_email", length = 100, nullable = false, unique = true)
    private String email;

    @OneToMany(mappedBy = "instructorId")
    private List<Course> courses;

}
