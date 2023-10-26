package lsz.spring.dto;

import lsz.auto.Moto;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class MainConfigClass {

    public static void main(String[] args) {

        ApplicationContext applicationContext = new AnnotationConfigApplicationContext(CarBeanConfig.class);

        Moto myDeviceBean6 = (Moto) applicationContext.getBean("motoBean");
        System.out.println("bean sin xml: " +myDeviceBean6);

    }
}
