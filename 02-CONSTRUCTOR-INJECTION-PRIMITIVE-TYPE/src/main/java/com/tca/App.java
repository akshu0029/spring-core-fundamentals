package com.tca;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.tca.bean.WelcomeBean;

public class App 
{
    public static void main(String[] args) 
    {
    	
    	
       ApplicationContext context = new ClassPathXmlApplicationContext("config.xml");
       
           
       WelcomeBean wb = (WelcomeBean) context.getBean("welcomeBean");
       
       int    id  = wb.getId();
       String msg = wb.getMessage();
       
       System.out.println(id);
       System.out.println(msg);
       
       
       
    }
}
