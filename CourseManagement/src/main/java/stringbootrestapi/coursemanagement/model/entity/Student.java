package stringbootrestapi.coursemanagement.model.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Table(name = "students")
@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder

public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "student_id")
    private int id;

    @Column(name = "student_name", length = 100, nullable = false)
    private String name;

    @Column(name = "student_email", nullable = false, unique = true)
    private String email;

    @OneToMany(mappedBy = "studentId")
    private List<StudentEnrollment> enrollments;

}
