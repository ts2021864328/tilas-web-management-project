package com.itheima.service.impl;

import com.itheima.mapper.EmpMapper;
import com.itheima.pojo.JobOption;
import com.itheima.service.ReportService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;


@Service
public class ReportServiceImpl implements ReportService {

    @Autowired
    private EmpMapper empMapper;

    /**
     * 统计职位以及对应员工人数
     */
    @Override
    public JobOption getEmpJobData() {
       // 1. 调用Mapper接口，获取统计数据
        // //List<Map<String, Integer>>也可以，只是Object是父类，可以多态
        List<Map<String, Object>> list = empMapper.countEmpJobData(); // map: pos:教研主管=num:1
                                                                      //      pos:学工主管=num:1 ....

        // 2. 组装结果，并返回
        // 遍历list，获取对应pos的职位名称，然后封装到新的jobList中
        List<Object> jobList = list.stream().map(dataMap -> dataMap.get("pos")).toList();

        // 遍历list，获取对应num的职位名称，然后封装到新的dataList中
        List<Object> dataList = list.stream().map(dataMap -> dataMap.get("num")).toList();

        return new JobOption(jobList, dataList);
    }

    /**
     * 统计员工性别人数
     */
    @Override
    public List<Map<String, Object>> getEmpGenderData() {
        return empMapper.countEmpGenderData(); //调用Mapper接口，获取员工性别人数的统计信息，其返回的结果就是List<Map<String, Object>>
                                               // map: name:男性员工=value:15
                                              //      name:女性员工=value:12
    }
}
