package com.itheima;

import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class LogTest {

    // 用Logback记录日志
    private static final Logger log = LoggerFactory.getLogger(LogTest.class);

    @Test
    public void testLog(){

        log.debug("开始计算...");

        int sum = 0;
        int[] nums = {1, 5, 3, 2, 1, 4, 5, 4, 6, 7, 4, 34, 2, 23};
        for (int num : nums) {
            sum += num;
        }

        log.info("计算结果为: "+sum);

        log.debug("结束计算...");

//Sysout是基于控制台记录日志 (不好）
// System.out.println("计算结果为: "+sum);
//System.out.println(LocalDateTime.now() + "结束计算...");
    }

}