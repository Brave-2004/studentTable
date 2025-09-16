package g50.groups.model;

import jakarta.persistence.*;
import jakarta.validation.Constraint;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.*;
import org.hibernate.annotations.Check;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
@Entity
public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotBlank
    @Size(max = 255, min = 3)
    private String firstName;

    @NotBlank
    @Size(max = 255, min = 3)
    private String lastName;

    @Email
    private String email;

    @Pattern(
            regexp = "^\\+998\\d{9}$",
            message = "Phone number must start with +998 and contain 12 digits in total"
    )
    @NotBlank
    private String phoneNumber;

    @ManyToOne
    @JoinColumn(name = "group_id", referencedColumnName = "id")
    private Groups group;


}
