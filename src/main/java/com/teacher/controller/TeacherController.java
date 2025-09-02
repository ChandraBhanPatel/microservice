    package com.teacher.controller;

	import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.teacher.entities.Teacher;
import com.teacher.services.TeacherServices;

	@RestController
	@RequestMapping("/teachers")
	public class TeacherController {
	    
	    @Autowired
	    private TeacherServices teacherServices;
	    
	    // Create
	    @PostMapping
	    public Teacher addTeacher(@RequestBody Teacher teacher) {
	        return teacherServices.create(teacher);
	    }
	    
	    @GetMapping("/all")
	    public List<Teacher> getTeacher(@RequestBody Teacher teacher) {
	        return teacherServices.get();
	    }
	    
	    
	    
	    @GetMapping("/{id}")
	    public Teacher getById(@PathVariable Integer id) {
	        return teacherServices.get(id);
	    }

	    // Update
	    @PutMapping("/update/{id}")
	    public Teacher updateTeacher(@PathVariable Integer id, @RequestBody Teacher teacher) {
	        return teacherServices.update(id, teacher);
	    }

	    
	    // Delete
	    @DeleteMapping("/delete/{id}")
	    public void delete(@PathVariable Integer id) {
	        teacherServices.delete(id);
	    }
	}

