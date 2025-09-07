package com.itheima.mapper;

import com.itheima.pojo.Emp;
import com.itheima.pojo.EmpQueryParam;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Options;
import org.apache.ibatis.annotations.Select;

import java.util.List;
import java.util.Map;

/**
 * 员工信息的Mapper接口
 */
@Mapper
public interface EmpMapper {

    /**
     * 分页查询员工列表，xml
     */
     List<Emp> list(EmpQueryParam empQueryParam);


    /**
     * 新增员工
     */
    @Options(useGeneratedKeys = true, keyProperty = "id") //获取到生成的id--主键返回
    @Insert("insert into emp(username, name, gender, phone, job, salary, image, entry_date, dept_id, create_time, update_time)" +
            "values(#{username}, #{name}, #{gender}, #{phone}, #{job}, #{salary}, #{image},#{entryDate},#{deptId},#{createTime},#{updateTime})")
    void insert(Emp emp);

    /**
     * 根据id批量删除员工的基本信息, SQL语句写在xml文件中
     */
    void deleteByIds(List<Integer> ids);

    /**
     * 根据id查询员工,以及员工工作经历,xml
     */
    Emp getById(Integer id);

    /**
     * 根据id更新员工基本信息,xml
     */
    void updateById(Emp emp);

    /**
     * 用map集合来封装统计后的职位以及对应的员工人数,xml
     */
    List<Map<String, Object>> countEmpJobData();  //List<Map<String, Integer>>也可以，只是Object是Integer的父类，可以多态

    /**
     * 用map集合来封装统计后的员工性别人数,xml
     */
    List<Map<String, Object>> countEmpGenderData();

    /**
     * 根据用户名和密码查询员工，用于登入
     */
    @Select("select id, username, name from emp where username = #{username} and password = #{password}")
    Emp selectByUsernameAndPassword(Emp emp);
}
