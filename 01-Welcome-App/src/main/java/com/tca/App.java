package com.tca;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.tca.bean.WelcomeBean;

/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) {
       ApplicationContext context= new ClassPathXmlApplicationContext("config.xml");
       
       Object obj = context.getBean(WelcomeBean.class);
       
       WelcomeBean wb =(WelcomeBean) obj;
       
       String msg = wb.getMessage();
       
       System.out.println(msg);
    }
}
