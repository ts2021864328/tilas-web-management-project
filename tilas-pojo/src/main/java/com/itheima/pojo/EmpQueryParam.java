package com.itheima.pojo;

import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

/**
 * 把参数存放到 EmpQueryParam 对象中
 */
@Data
public class EmpQueryParam {
    private Integer page = 1; // 默认从第一页开始查询
    private Integer pageSize = 10; // 默认显示10条数据
    private String name;
    private Integer gender;
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate begin;
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate end;
}
