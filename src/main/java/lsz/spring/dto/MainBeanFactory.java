package lsz.spring.dto;

import org.springframework.beans.factory.BeanFactory;
import org.springframework.beans.factory.xml.XmlBeanFactory;
import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.Resource;

public class MainBeanFactory {

    public static void main(String[] args) {

        IoTDevice myConstruectedOject = new IoTDevice();

        System.out.println("sin dependencias: " + myConstruectedOject);

        System.out.println("BeanFactory:");

        Resource resource = new ClassPathResource("applicationContext.xml");

        BeanFactory beanFactory = new XmlBeanFactory(resource);

        IoTDevice myDeviceBean = (IoTDevice) beanFactory.getBean("myIOTDeviceBean");

        System.out.println("deprecated factory: " +myDeviceBean);

    }
}
