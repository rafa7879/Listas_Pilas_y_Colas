package co.edu.uptc.pojo;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Product {
    private float id;
    private String description;
    private double price;
    private MeasurementUnit measurementUnit;
}
