package com.itheima.service;

import com.itheima.pojo.Clazz;
import com.itheima.pojo.ClazzQueryParam;
import com.itheima.pojo.PageResult;

import java.util.List;

public interface ClazzService {
    /**
     * 查询所有班级信息
     */
    List<Clazz> findAll();

    /**
     * 分页查询班级信息
     */
    PageResult<Clazz> page(ClazzQueryParam clazzQueryParam);

    /**
     * 根据id删除班级
     */
    void deleteById(Integer id);

    /**
     * 添加班级
     */
    void add(Clazz clazz);

    /**
     * 根据id查询班级信息
     */
    Clazz getById(Integer id);

    /**
     * 修改班级信息
     */
    void update(Clazz clazz);
}
