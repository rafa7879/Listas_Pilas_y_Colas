package co.edu.uptc.pojo;
import java.time.LocalDate;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Person {
    private float     id;
    private String    name;
    private String    lastName;
    private char      gender;
    private LocalDate birthdate;
}
