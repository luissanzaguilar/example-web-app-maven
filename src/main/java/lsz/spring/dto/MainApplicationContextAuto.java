package lsz.spring.dto;

import lsz.auto.Car;
import lsz.auto.Moto;
import org.springframework.beans.factory.BeanFactory;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class MainApplicationContextAuto {

    public static void main(String[] args) {

        ApplicationContext applicationContext = new ClassPathXmlApplicationContext("applicationContextAutoConfig.xml");

        Moto myDeviceBean6 = (Moto) applicationContext.getBean("motoBean");
        System.out.println("bean anidado con properties: " +myDeviceBean6);

    }
}
