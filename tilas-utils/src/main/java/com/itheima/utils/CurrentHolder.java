package com.itheima.utils;

/**
 * ThreadLocal: 此线程的本地存储，
 * 在用户登录时，是一个线程
 * 获取当前登录用户的id的工具类，并存在当前线程的ThreadLocal变量中
 */
public class CurrentHolder {

    private static final ThreadLocal<Integer> CURRENT_LOCAL = new ThreadLocal<>();;

    public static void setCurrentId(Integer employeeId) {
        CURRENT_LOCAL.set(employeeId);
    }

    public static Integer getCurrentId() {
        return CURRENT_LOCAL.get();
    }

    public static void remove() {
        CURRENT_LOCAL.remove();
    }
}