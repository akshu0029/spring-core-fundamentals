package com.tca.config;

import java.util.HashMap;
import java.util.Map;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

import com.tca.model.Student;

@Configuration
@ComponentScan(basePackages={"com.tca","com.tca.repository"})
@ComponentScan(basePackages="com.tca.service")
public class AppConfig
{
	
	@Bean
	@Primary
	Map<String, Student> getStudentStore()
	{
		Student s1 = new Student("Sachin", "NeW Sangvi", 60.0 );
		Student s2 = new Student("Sourabh", "Aundh", 70.0);

		Map<String, Student> hmob = new HashMap<>();

		hmob.put("SB-1", s1);
		hmob.put("SB-2", s2);
		
		return hmob;
	}
	
	
	@Bean
	@Primary
	Map<String, Student> getStudentStore2()
	{
		Student s1 = new Student("AAAA", "Mumbai", 60.0 );
		Student s2 = new Student("BBBB", "Pune", 70.0);

		Map<String, Student> hmob = new HashMap<>();

		hmob.put("SB-3", s1);
		hmob.put("SB-4", s2);
		
		return hmob;
	}
}



