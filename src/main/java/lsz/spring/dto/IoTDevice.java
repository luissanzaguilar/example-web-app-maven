package lsz.spring.dto;


import lombok.Data;
import lombok.ToString;

@Data
@ToString
public class IoTDevice {
    private String device = "Air Conditioner";
    private String description = "Temperature sensor";

}
