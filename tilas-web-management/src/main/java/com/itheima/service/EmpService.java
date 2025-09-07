package com.itheima.service;

import com.itheima.pojo.Emp;
import com.itheima.pojo.EmpQueryParam;
import com.itheima.pojo.LoginInfo;
import com.itheima.pojo.PageResult;

import java.util.List;

public interface EmpService {
    /**
     * 分页查询
     *
     */
//    PageResult<Emp> page(Integer page, Integer pageSize, String name, Integer gender, LocalDate begin, LocalDate end);
    PageResult<Emp> page(EmpQueryParam empQueryParam);

    /**
     * 新增员工
     */
    void save(Emp emp);

    /**
     * 根据id批量删除员工
     */
    void delete(List<Integer> ids);

    /**
     * 根据id查询员工,以及员工工作经历
     */
    Emp getById(Integer id);

    /**
     * 修改员工信息，以及工作经历信息
     */
    void update(Emp emp);

    /**
     * 员工登录
     */
    LoginInfo login(Emp emp);
}
