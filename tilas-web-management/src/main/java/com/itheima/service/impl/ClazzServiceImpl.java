package com.itheima.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.itheima.mapper.ClazzMapper;
import com.itheima.pojo.Clazz;
import com.itheima.pojo.ClazzQueryParam;
import com.itheima.pojo.PageResult;
import com.itheima.service.ClazzService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ClazzServiceImpl implements ClazzService {

    @Autowired
    private ClazzMapper clazzMapper;


    /**
     * 分页查询班级信息
     */
    @Override
    public PageResult<Clazz> page(ClazzQueryParam clazzQueryParam) {
        // 1. 设置分页参数
        PageHelper.startPage(clazzQueryParam.getPage(), clazzQueryParam.getPageSize());
        // 2. 执行查询
        List<Clazz> empList = clazzMapper.list(clazzQueryParam);

        //  班级状态 - 当前时间 > 结课时间：状态未 已结课。
        //          -  当前时间 < 开课时间：状态未 未开班。
        //          - 否则，就是 在读中
        empList.stream().forEach(clazz -> {
            if(LocalDateTime.now().isAfter(clazz.getEndDate().atStartOfDay())){
                clazz.setStatus("已结课");
            } else if (LocalDateTime.now().isBefore(clazz.getBeginDate().atStartOfDay())) {
                clazz.setStatus("未开班");
            }
            else{
                clazz.setStatus("在读中");
            }
        });


        //3. 解析查询结果，并封装
        Page<Clazz> p = (Page<Clazz>)empList; //强转为Page,然后获取总记录数和结果列表
        return new PageResult<>(p.getTotal(), p.getResult());
    }

    /**
     * 根据id删除班级
     */
    @Override
    public void deleteById(Integer id) {
        clazzMapper.deleteById(id);
    }

    /**
     * 添加班级
     */
    @Override
    public void add(Clazz clazz) {
        clazz.setCreateTime(LocalDateTime.now());
        clazz.setUpdateTime(LocalDateTime.now());
        clazzMapper.add(clazz);
    }

    /**
     * 根据id查询班级
     */
    @Override
    public Clazz getById(Integer id) {
        return clazzMapper.getById(id);
    }

    /**
     * 修改班级
     */
    @Override
    public void update(Clazz clazz) {
        clazz.setUpdateTime(LocalDateTime.now());

        clazzMapper.update(clazz);
    }

    /**
     * 查询所有班级信息
     */
    @Override
    public List<Clazz> findAll() {
        return clazzMapper.findAll();
    }
}
