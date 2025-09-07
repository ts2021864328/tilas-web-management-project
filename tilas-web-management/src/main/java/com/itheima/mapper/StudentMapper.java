package com.itheima.mapper;

import com.itheima.pojo.Student;
import com.itheima.pojo.StudentQueryParam;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface StudentMapper {
    /**
     * 查询学生列表,xml
     */
    List<Student> list(StudentQueryParam studentQueryParam);

    /**
     * 根据id删除学生,xml
     */
    void deleteByIds(int[] ids);

    /**
     * 添加学生
     */
    @Insert("insert into student(name, no, gender, phone, id_card, is_college, address, degree, graduation_date, clazz_id, create_time, update_time) " +
            "values(#{name}, #{no},#{gender},#{phone},#{idCard},#{isCollege},#{address},#{degree},#{graduationDate},#{clazzId}, #{createTime}, #{updateTime})")
    void add(Student student);

    /**
     * 根据id查询学生,xml
     */
    Student getById(Integer id);

    /**
     * 修改学生,xml
     */
    void update(Student student);
}
