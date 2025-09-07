package com.itheima.controller;

import com.itheima.pojo.PageResult;
import com.itheima.pojo.Result;
import com.itheima.pojo.Student;
import com.itheima.pojo.StudentQueryParam;
import com.itheima.service.StudentService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RequestMapping("/students")
@RestController
public class StudentController {

    @Autowired
    private StudentService studentService;

    /**
     * 查询所有学生信息,并分页
     *
     */
    @GetMapping
    public Result page(StudentQueryParam studentQueryParam) {
        log.info("查询所有学生信息,并分页");
        PageResult<Student> studentList = studentService.page(studentQueryParam);
        return Result.success(studentList);
    }

    /**
     * 根据id批量删除学生
     *
     */
    @DeleteMapping("/{ids}")
    public Result delete(@PathVariable int[] ids){
        log.info("根据id批量删除学生: {}", ids);
        studentService.delete(ids);
        return Result.success();
    }

    /**
     * 添加学生
     *
     */
    @PostMapping
    public Result add(@RequestBody Student student){
        log.info("添加学生: {}", student);
        studentService.add(student);
        return Result.success();
    }

    /**
     * 根据id查找学生数据,查询回显:在修改学生数据之前，先显示要修改的学生数据
     *
     */
    @GetMapping("/{id}")
    public Result getInfo(@PathVariable Integer id){
        log.info("根据id查询员工信息: {}", id);
        Student student = studentService.getById(id);
        return Result.success(student);
    }

    /**
     * 修改学生数据
     *
     */
    @PutMapping
    public Result update(@RequestBody Student student){
        log.info("修改学生信息: {}", student);
        studentService.update(student);
        return Result.success();
    }

    /**
     * 根据id找到违纪的学生，再更新该学生的违纪次数，更新违纪分数
     */
    @PutMapping("/violation/{id}/{score}")
    public Result updateViolation(@PathVariable Integer id, @PathVariable Integer score){
        log.info("违纪的学生是: {}", id);
        studentService.updateViolation(id, score);
        return Result.success();
    }
}
