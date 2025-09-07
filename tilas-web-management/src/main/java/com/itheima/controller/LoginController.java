package com.itheima.controller;

import com.itheima.pojo.Emp;
import com.itheima.pojo.LoginInfo;
import com.itheima.pojo.Result;
import com.itheima.service.EmpService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


/**
 * 登入Controller
 */
@Slf4j
@RequestMapping("/login")
@RestController
public class LoginController {

    @Autowired
    private EmpService empService;

    @PostMapping
    public Result login(@RequestBody Emp emp){
        log.info("员工登入: {}", emp);
        LoginInfo info = empService.login(emp); //调用service层，获取员工信息，封装成LoginInfo对象

        // 判断：如果登入成功，则返回员工信息
        if(info != null){
            return Result.success(info);
        }
        // 登入失败
        return Result.error("用户名或密码错误");


    }
}
