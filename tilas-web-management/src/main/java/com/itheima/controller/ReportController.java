package com.itheima.controller;

import com.itheima.pojo.JobOption;
import com.itheima.pojo.Result;
import com.itheima.service.ReportService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@Slf4j
@RequestMapping("/report")
@RestController
public class ReportController {

    @Autowired
    private ReportService reportService;


    /**
     * 统计职位以及对应员工人数
     */
    @GetMapping("/empJobData")
    public Result getEmpJobData(){
        log.info("统计职位以及对应员工人数");
        JobOption jobOption = reportService.getEmpJobData(); //调用service层，并封装成JobOption对象（jobList和dataList)
        return Result.success(jobOption); //把封装好的jobOption对象数据（jobList和dataList)返回给前端
    }

    /**
     * 统计员工性别人数
     */
    @GetMapping("/empGenderData")
    public Result getEmpGenderData(){
        log.info("统计员工性别");
        List<Map<String, Object>> genderList = reportService.getEmpGenderData(); //调用service层，封装成Map集合 如：男=12，女=23
        return Result.success(genderList);
    }
}
