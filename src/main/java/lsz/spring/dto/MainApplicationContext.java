package lsz.spring.dto;

import lsz.auto.Car;
import org.springframework.beans.factory.BeanFactory;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class MainApplicationContext {

    public static void main(String[] args) {

        ApplicationContext applicationContext = new ClassPathXmlApplicationContext("applicationContext.xml");

        IoTDevice myDeviceBean = (IoTDevice) applicationContext.getBean("myIOTDeviceBean");

        System.out.println("bean application context: " +myDeviceBean);

        BeanFactory beanFactory = (BeanFactory) applicationContext;

        IoTDevice myDeviceBean2 = (IoTDevice) beanFactory.getBean("myIOTDeviceBean");

        myDeviceBean2.setDevice("Temperature sensor");
        myDeviceBean2.setDescription("Air Conditioner");

        System.out.println("bean application context casted to bean factory: " +myDeviceBean2);

        IoTDevice myDeviceBean3 = applicationContext.getBean("myBean2", IoTDevice.class);

        System.out.println("bean application context: " +myDeviceBean3);


        Car myDeviceBean4 = (Car) applicationContext.getBean("mybean1");

        Car myDeviceBean5 = (Car) applicationContext.getBean("mybean2");

        System.out.println("bean anidado con constructor: " +myDeviceBean4);
        System.out.println("bean anidado con properties: " +myDeviceBean5);



        Car myDeviceBean6 = (Car) applicationContext.getBean("mybean3");
        System.out.println("bean anidado con properties: " +myDeviceBean6);

    }
}
