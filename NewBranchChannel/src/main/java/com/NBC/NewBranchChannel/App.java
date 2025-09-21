package com.NBC.NewBranchChannel;

import org.springframework.context.annotation.ClassPathBeanDefinitionScanner;
import org.springframework.context.aot.ApplicationContextAotGenerator;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.NBC.beans.Teller;

/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) {
    	String config="/com/NBC/resources/ApplicationContext.xml";
        ClassPathXmlApplicationContext context = new ClassPathXmlApplicationContext(config);
        Teller Obj = (Teller)context.getBean("teller01");
        System.out.println(Obj);
    }
}
