package com.itheima.anno;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target(ElementType.METHOD) // Log注解只能用在方法上
@Retention(RetentionPolicy.RUNTIME) //  Log注解在运行时一直保留
public @interface Log {
}