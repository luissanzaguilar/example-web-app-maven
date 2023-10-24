package lsz.spring.dto;


import lombok.Data;
import lombok.ToString;

@Data
@ToString
public class IoTDevice {
    private String device;
    private String description;

    public IoTDevice() {
        System.out.println("Consrturctecd");
    }
}
