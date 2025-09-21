package com.NBC.Main;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.NBC.beans.Login;

public class Main {
	 public static void main(String[] args) {
		 String conf = "/com/NBC/Resources/applicationContext.xml";
		ApplicationContext context= new  ClassPathXmlApplicationContext(conf);
		Login l = (Login)context.getBean("NBCLogin");
		l.display();
	}
}
