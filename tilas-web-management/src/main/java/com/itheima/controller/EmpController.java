package com.itheima.controller;

import com.itheima.pojo.Emp;
import com.itheima.pojo.EmpQueryParam;
import com.itheima.pojo.PageResult;
import com.itheima.pojo.Result;
import com.itheima.service.EmpService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 员工管理的Controller
 **/
@RequestMapping("/emps")
@Slf4j
@RestController
public class EmpController {

    @Autowired
    private EmpService empService;



    /**
     * 分页查询
     * 把需要用到的参数都存放进EmpQueryParam对象中,这样就能直接用这个对象,
     * 如果以后参数变动，Controller就不需要动了
     */
    @GetMapping
    public Result page(EmpQueryParam empQueryParam) {
        log.info("分页查询: {}", empQueryParam);
        PageResult<Emp> pageResult = empService.page(empQueryParam);
        return Result.success(pageResult);
    }

    /**
     * 新增员工
     */
    @PostMapping
    public Result save(@RequestBody Emp emp){
        log.info("新增员工: {}", emp);
        empService.save(emp);
        return Result.success();
    }

    /**
     * 根据id批量删除员工 - List集合
     */
    @DeleteMapping
    public Result delete(@RequestParam List<Integer> ids){ //如果前端传递的参数是List集合，要用@RequestParam
        log.info("根据id批量删除员工: {}", ids);
        empService.delete(ids);
        return Result.success();
    }

    /**
     * 根据id查询员工信息，以及封装在Emp里的员工工作经历信息-查询回显:在修改员工数据之前，先显示要修改的员工数据
     */
    @GetMapping("/{id}")
    public Result getInfo(@PathVariable Integer id){
        log.info("根据id查询员工信息: {}", id);
        // 调用Servicec层方法，并返回Emp为查询结果
        Emp emp = empService.getById(id);
        return Result.success(emp); // 返回查询结果emp给前端

    }

    /**
     * 修改员工信息
     */
    @PutMapping
    public Result update(@RequestBody Emp emp){
        log.info("修改员工信息: {}", emp);
        empService.update(emp); //调用service层
        return Result.success();
    }
}
