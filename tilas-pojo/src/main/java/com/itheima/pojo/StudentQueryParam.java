package com.itheima.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
/**
 * 学生列表查询且分页展示所用到的参数
 */
public class StudentQueryParam {
    private String name;
    private Integer degree;  // 学历(1:初中,2:高中,3:大专,4:本科,5:硕士,6:博士)
    private Integer clazzId;
    private Integer page = 1; // 默认页码
    private Integer pageSize = 10; // 默认每页显示的记录数

}
