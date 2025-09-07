package com.itheima.aop;

import com.itheima.mapper.OperateLogMapper;
import com.itheima.pojo.OperateLog;
import com.itheima.utils.CurrentHolder;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.Arrays;

/**
 * 操作日志切面类，记录前端的操作（Dept的增删改）并保存日志到数据库，如：哪个员工进行了哪些操作都会被记录下来
 */
@Slf4j
@Aspect //  表示这是一个切面类
@Component
public class OperationLogAspect {

    @Autowired
    private OperateLogMapper operateLogMapper;

    @Around("@annotation(com.itheima.anno.Log)") //用注解的方法指定哪些目标方法会应用logOperation(), 要在目标方法上加Log注解
    public Object logOperation(ProceedingJoinPoint joinPoint) throws Throwable {
        long startTime = System.currentTimeMillis();

        Object result = joinPoint.proceed(); //获取目标方法

        //计算耗时
        long endTime = System.currentTimeMillis();
        long costTime = endTime - startTime;

        OperateLog olog = new OperateLog(); // 创建olog对像
        olog.setOperateEmpId(getCurrentUserId());
        olog.setOperateTime(LocalDateTime.now());
        olog.setClassName(joinPoint.getTarget().getClass().getName()); //类名
        olog.setMethodName(joinPoint.getSignature().getName()); // 方法名
        olog.setMethodParams(Arrays.toString(joinPoint.getArgs())); // 方法参数，存进Array里
        olog.setReturnValue(result != null ? result.toString(): "void"); // 如果result不为null，则转成String存起来，否则存为"void"
        olog.setCostTime(costTime);

        log.info("记录操作日志：{} ", olog);

        operateLogMapper.insert(olog); // 保存操作日志到数据库里

        return result;

    }

    /**
     * 获取当前用户id
     */
    private Integer getCurrentUserId() {
        return CurrentHolder.getCurrentId(); // 拿到存储在当前线程（登录）的ThreadLocal的员工id
    }

}
