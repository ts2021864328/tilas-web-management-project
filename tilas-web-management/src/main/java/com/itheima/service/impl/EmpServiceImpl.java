package com.itheima.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.itheima.mapper.EmpExprMapper;
import com.itheima.mapper.EmpMapper;
import com.itheima.pojo.*;
import com.itheima.service.EmpService;
import com.itheima.utils.JwtUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class EmpServiceImpl implements EmpService {

    @Autowired
    private EmpMapper empMapper;

    @Autowired
    private EmpExprMapper  empExprMapper;


    /**
     * 分页查询员工信息
     */
    @Override
    public PageResult<Emp> page(EmpQueryParam empQueryParam){
        // 1. 设置分页参数
        PageHelper.startPage(empQueryParam.getPage(), empQueryParam.getPageSize());
        // 2. 执行查询
        List<Emp> empList = empMapper.list(empQueryParam);

        //3. 解析查询结果，并封装
        Page<Emp> p = (Page<Emp>)empList; //强转为Page,然后获取总记录数和结果列表
        return new PageResult<>(p.getTotal(), p.getResult());
    }

//    @Transactional // 事务管理（要么一起通过，要么一起报错），// 通过就提交事务，但凡有一部分没通过，就会回滚事务（就连通过的那部分也回滚）
//                  //推荐在访问“多次”数据库的业务层的方法上加，如果只访问了数据库一次，就没必要加，因为也就不会出现一个通过了，另一个没通过的情况
    @Transactional(rollbackFor = {Exception.class}) //Transactional默认情况下，只有RuntimeException才会回滚事务，其他则不会回滚事务
                                                 // 所以可以用rollbackFor={Exception.class}来指定任何的异常都回滚事务
    @Override
    public void save(Emp emp) {
        // 1. 调用Mapper接口，保存员工基本信息。 补全基础属性 - createTime, updateTime, 因为前端能传递其他的，但是没法传递时间，所以要补全
        emp.setCreateTime(LocalDateTime.now());
        emp.setUpdateTime(LocalDateTime.now());
        empMapper.insert(emp);

        // 2. 保存员工工作经历信息
        List<EmpExpr> exprList = emp.getExprList();
        if(!CollectionUtils.isEmpty(exprList)) {
            //遍历集合，为empID赋值
            exprList.forEach(empExpr -> {
                empExpr.setEmpId(emp.getId());
            });

            empExprMapper.insertBatch(exprList); // insertBatch()批量保存，一位员工可以有多个工作经历
        }
    }

    /**
     * 根据id批量删除员工
     */
    @Transactional(rollbackFor = {Exception.class})
    @Override
    public void delete(List<Integer> ids) {
        // 1. 调用Mapper层批量删除员工信息
        empMapper.deleteByIds(ids);
        // 2. 删除完员工，还要调用Mapper层，根据员工id批量删除员工工作经历信息
        empExprMapper.deleteByEmpIds(ids);
    }

    /**
     *  根据id查询员工,以及员工工作经历
     */
    @Override
    public Emp getById(Integer id) {
        return empMapper.getById(id); //调用Mapper层，根据id查询员工信息
    }

    /**
     *  修改员工信息，以及工作经历信息
     */
    @Transactional(rollbackFor = Exception.class)
    @Override
    public void update(Emp emp) {
        // 1. 根据id修改员工信息
        emp.setUpdateTime(LocalDateTime.now()); //补全时间
        empMapper.updateById(emp);

        // 2. 根据id修改员工工作经历信息
        // 2.1 先根据id删除原来的工作经历
        empExprMapper.deleteByEmpIds(Arrays.asList(emp.getId())); // 每段工作经历都link了同一个员工id，
                                                                  // Arrays.asList()把id转为List，来进行批量删除这个id所拥有的全部工作经历

        // 2.2 再添加这个员工新的工作经历
        List<EmpExpr> exprList = emp.getExprList();
        // 在前端，点击了“添加工作经历”的按钮后，会出现一个框，让你填写工作经历，这个框的出现时，exprList会添加一个（不为空）
        // 如果集合为空，说明压根没点“添加工作经历”，就不用后续操作了，如果不为空，说明点过了“添加工作经历的按钮”。
        if(!CollectionUtils.isEmpty(exprList)){
            exprList.forEach(empExpr -> empExpr.setEmpId(emp.getId())); //把新添加的该工作经历绑定给这个员工id

            empExprMapper.insertBatch(exprList); //批量保存员工工作经历
        }

    }

    /**
     * 登录
     */
    @Override
    public LoginInfo login(Emp emp) {
        // 1. 调用Mapper接口，根据用户名和密码查询员工信息
        Emp e = empMapper.selectByUsernameAndPassword(emp);

        // 2. 判断：员工是个否存在，如果存在，组装登入成功信息， 不存在就返回null给Controller，示意登入失败

        if(e != null){ // 登入成功
            //生成JwtToken
            Map<String, Object> claims = new HashMap<>();
            claims.put("id", e.getId());
            claims.put("username", e.getUsername());
            String jwt = JwtUtils.generateToken(claims);

            return new LoginInfo(e.getId(), e.getUsername(), e.getName(), jwt);
        }
        return null; // 登入失败
    }
}
