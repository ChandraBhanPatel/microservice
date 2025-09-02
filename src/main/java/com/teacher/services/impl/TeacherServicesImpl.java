package com.teacher.services.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.teacher.entities.Teacher;
import com.teacher.repositories.TeacherRepository;
import com.teacher.services.TeacherServices;

@Service
public class TeacherServicesImpl implements TeacherServices {

    @Autowired
    private TeacherRepository teacherRepository;

    @Override
    public Teacher create(Teacher teacher) {
        return teacherRepository.save(teacher);
    }

    @Override
    public List<Teacher> get() {
        return teacherRepository.findAll();
    }


    @Override
    public Teacher update(Integer id, Teacher teacher) {
        return teacher; 
    }

    @Override
    public void delete(Integer id) {
        teacherRepository.deleteById(id);
    }

	@Override
	public Teacher get(Integer id) {
		return teacherRepository.findById(id).orElseThrow(null);
	}
}
