package co.edu.uptc.pojo;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Accounting {
    private String description;
    private boolean movementType;
    private double movementValue;
    private LocalDateTime date;  
}
