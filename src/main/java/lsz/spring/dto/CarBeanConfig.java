package lsz.spring.dto;

import lsz.auto.Car;
import lsz.auto.Engine;
import lsz.auto.Moto;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class CarBeanConfig {

    @Bean
    public Moto motoBean() {
        Moto moto = new Moto();
        moto.setModel("model");
        moto.setModel("model");
        return moto;
    }

    @Bean(name="engineBean2")
    public Engine engineBean() {
        Engine engine = new Engine();
        engine.setConstructor("constr");
        engine.setPower(13);
        return engine;
    }

}
