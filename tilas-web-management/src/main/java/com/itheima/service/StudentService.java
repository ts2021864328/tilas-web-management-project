package com.itheima.service;

import com.itheima.pojo.PageResult;
import com.itheima.pojo.Student;
import com.itheima.pojo.StudentQueryParam;

public interface StudentService {
    /**
     * 查询所有学生信息
     */
    PageResult<Student> page(StudentQueryParam studentQueryParam);

    /**
     * 根据id批量删除学生信息
     */
    void delete(int[] ids);

    /**
     * 添加学生信息
     */
    void add(Student student);

    /**
     * 根据id查询学生信息
     */
    Student getById(Integer id);

    /**
     * 修改学生信息
     */
    void update(Student student);

    /**
     * 根据id找到违纪的学生，再更新该学生的违纪次数，更新违纪分数
     */
    void updateViolation(Integer id, Integer score);
}
