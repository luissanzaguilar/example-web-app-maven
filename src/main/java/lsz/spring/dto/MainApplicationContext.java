package lsz.spring.dto;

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


    }
}
