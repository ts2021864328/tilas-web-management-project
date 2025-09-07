package com.itheima.pojo;

import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

@Data
/**
 * 把参数封装成对象，这样，以后参数变动，对象不用变动
 */
public class ClazzQueryParam {
    private Integer page = 1; // 默认从第一页开始查询
    private Integer pageSize = 10; // 默认显示10条数据
    private String name;
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate begin;
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate end;
}
