package lsz.auto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;

@Data
@ToString
public class Moto {
    private String brand;
    private String model;

    @Autowired(required = false)
    @Qualifier("engineBean")
    private Engine engine;

    private Engine engine2;

    private Engine engine3;

    public Moto() {

        System.out.println("Default constructor");

    }

    @Autowired
    @Qualifier("engineBean2")
    public void setEngine2(Engine engine) {
        System.out.println("setter");

        this.engine2 = engine;
    }

    @Autowired(required = false)
    public Moto(String brand, String model, @Qualifier("engineBean") Engine engine) {
        this.brand = brand;
        this.model = model;
        this.engine3 = engine;
        System.out.println("constructor");
    }

}
