package com.itheima.mapper;

import com.itheima.pojo.EmpExpr;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 员工工作经历的Mapper接口
 */
@Mapper
public interface EmpExprMapper {
    /**
     * 批量保存员工工作经历信息，xml
     */
    void insertBatch(List<EmpExpr> exprList);

    /**
     * 根据员工id批量删除员工工作经历信息, xml
     */
    void deleteByEmpIds(List<Integer> empIds);
}
