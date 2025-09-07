package com.itheima.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.itheima.mapper.StudentMapper;
import com.itheima.pojo.PageResult;
import com.itheima.pojo.Student;
import com.itheima.pojo.StudentQueryParam;
import com.itheima.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class StudentServiceImpl implements StudentService {

    @Autowired
    private StudentMapper  studentMapper;

    /**
     * 查询所有学生信息,并分页
     */

    @Override
    public PageResult<Student> page(StudentQueryParam studentQueryParam) {

        // 1. 设置分页参数
        PageHelper.startPage(studentQueryParam.getPage(), studentQueryParam.getPageSize());
        // 2. 执行查询
        List<Student> studentList = studentMapper.list(studentQueryParam);

        //3. 解析查询结果，并封装
        Page<Student> p = (Page<Student>)studentList; //强转为Page,然后获取总记录数和结果列表
        return new PageResult<>(p.getTotal(), p.getResult());

    }

    /**
     * 根据id删除学生信息
     */
    @Override
    public void delete(int[] ids) {
        studentMapper.deleteByIds(ids);
    }

    /**
     * 添加学生信息
     */
    @Override
    public void add(Student student) {
        student.setCreateTime(LocalDateTime.now());
        student.setUpdateTime(LocalDateTime.now());
        studentMapper.add(student);
    }

    /**
     * 根据id查询学生信息
     */
    @Override
    public Student getById(Integer id) {
        return studentMapper.getById(id);
    }

    /**
     * 修改学生信息
     */
    @Override
    public void update(Student student) {
        student.setUpdateTime(LocalDateTime.now());
        studentMapper.update(student);
    }

    /**
     * 根据id找到违纪的学生，再更新该学生的违纪次数，更新违纪分数
     */
    @Transactional(rollbackFor = Exception.class) //Transactional默认情况下，只有Runtime才会回滚事务，所以要设置成Exception来接收所有
    @Override
    public void updateViolation(Integer id, Integer score) {
        // 1. 调用mapper接口，用id找到违纪的学生
        Student student = studentMapper.getById(id);
        if(student == null){
            throw new RuntimeException("该学生不存在");
        }

        // 2. 检查扣分的数量是否合理
        if(score <= 0){
            throw new RuntimeException("扣分数量必须大于0");
        }

        // 3. 更新学生的updateTime和violationCount和violationScore,最后再调用mapper接口来更新学生数据
        student.setUpdateTime(LocalDateTime.now());

        student.setViolationCount((short) (student.getViolationCount() + 1)); //violationCount和violationScore都是short类型，所以要强转

        student.setViolationScore((short) (student.getViolationScore() + score));

        studentMapper.update(student);
    }
}
