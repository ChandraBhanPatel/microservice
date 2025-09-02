package com.teacher.services;
 
import java.util.List;

import com.teacher.entities.Teacher;

public interface TeacherServices {
	
	Teacher create(Teacher teacher);

	List<Teacher> get();
	
	Teacher get(Integer id);


	// Update
	Teacher update(Integer id, Teacher teacher);

	// Delete
	void delete(Integer id);


}
