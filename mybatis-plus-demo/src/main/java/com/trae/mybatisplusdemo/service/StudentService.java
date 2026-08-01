package com.trae.mybatisplusdemo.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.trae.mybatisplusdemo.entity.Student;

import java.util.List;

public interface StudentService extends IService<Student> {
    void addTwoStudents(Student s1, Student s2);
    Page<Student> searchStudents(int pageNum, int pageSize, Integer minAge, String gender, String nameKeyword);
    boolean addstudent(Student student);
    boolean importStudents(List<Student> students);
}
