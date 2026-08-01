package com.trae.mybatisplusdemo.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.trae.mybatisplusdemo.entity.Student;
import com.trae.mybatisplusdemo.mapper.StudentMapper;
import com.trae.mybatisplusdemo.service.StudentService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class StudentServiceImpl extends ServiceImpl<StudentMapper, Student> implements StudentService {

    @Override
    @Transactional
    public void addTwoStudents(Student s1, Student s2){
        baseMapper.insert(s1);
        baseMapper.insert(s2);
    }

    @Override
    public Page<Student> searchStudents(int pageNum, int pageSize, Integer minAge, String gender, String nameKeyword){
        LambdaQueryWrapper<Student> wrapper = new LambdaQueryWrapper<>();
        Page<Student> page = new Page<>(pageNum, pageSize);

        wrapper.ge(minAge != null, Student::getAge, minAge);
        wrapper.eq(gender != null, Student::getGender, gender);
        wrapper.likeRight(nameKeyword != null, Student::getName, nameKeyword);
        return baseMapper.selectPage(page, wrapper);
    }

    @Override
    public boolean addstudent(Student student){
        LambdaQueryWrapper<Student> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Student::getPhone, student.getPhone());
        Long count = baseMapper.selectCount(wrapper);

        if (count > 0){
            return false;
        }

        return save(student);
    }

    @Override
    @Transactional
    public boolean importStudents(List<Student> students){
        return saveBatch(students);

    }
}


