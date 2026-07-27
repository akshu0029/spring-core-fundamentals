package com.tca.repository;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Repository;

import com.tca.model.Student;

@Repository
public class StudentRepository 
{
	@Autowired
	@Qualifier("getStudentStore")
	private Map<String, Student> hm;
	
	public Student findById(String studentId) // studentId="SB-2"
	{
		return   hm.get(studentId);
	}
		
	public Map<String, Student> findAll()
	{
		return hm;
	}
}











