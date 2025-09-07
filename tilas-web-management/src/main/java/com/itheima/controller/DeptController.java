package com.itheima.controller;

import com.itheima.anno.Log;
import com.itheima.pojo.Dept;
import com.itheima.pojo.Result;
import com.itheima.service.DeptService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j // lombok提供的注解，加了这个就可以使用log，打印日志
@RestController //  @Controller + @ResponseBody, responsebody会将方法的返回值自动封装成json响应给前端
public class DeptController {

    @Autowired
    private DeptService deptService;

    @GetMapping("/depts")
    public Result list(){
        log.info("查询全部的部门数据");
        List<Dept> deptList = deptService.findAll(); // 调用service层方法
        return Result.success(deptList); // 输出给前端的信息
    }

    /**
     * 删除部门
     */
    @Log // 加了Log注解，会标记这个方法为目标方法，在aop里记录日志
    @DeleteMapping("/depts")
    public Result delete(Integer id){

        deptService.deleteById(id);
        log.info("删除部门: {}", id);
        return Result.success(); //输出给前端的信息
    }

    /**
     * 添加部门
     */
    @Log // 加了Log注解，会标记这个方法为目标方法，在aop里记录日志
    @PostMapping("/depts")
    public Result add(@RequestBody Dept dept){
        deptService.add(dept); //  调用service层方法
        log.info("添加部门: {}" ,dept);
        return Result.success();
    }

    /**
     * 根据id查询部门， 查询回显，用于修改数据之前，先显示要修改的原部门的名字
     */
    @GetMapping("/depts/{id}")
    public Result getInfo(@PathVariable Integer id){
        Dept dept = deptService.getById(id); // 调用Servicec层方法，并返回dept为查询结果
        log.info("查询部门: {}", id);
        return Result.success(dept); //返回查询结果dept给前端
    }

    /**
     * 修改部门
     * 修改数据，修改数据后，点击修改按钮，修改数据
     */
    @Log // 加了Log注解，会标记这个方法为目标方法，在aop里记录日志
    @PutMapping("/depts")
    public Result update(@RequestBody Dept dept){
//        System.out.println("修改部门: " + dept);
        log.info("修改部门: {}", dept);
        deptService.update(dept); //  调用service层方法
        return Result.success();
    }
}
