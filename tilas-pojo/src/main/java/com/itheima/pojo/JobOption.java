package com.itheima.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
/**
 * 这个类是用来给前端返回每个职位以及对应的数据（人数），用来制作柱状图统计
 */
public class JobOption {
    private List jobList; // 职位列表
    private List dataList; //职位对应的数据列表，如每个职位的人数
}
