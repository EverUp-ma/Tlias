package com.myb.utils;

public class CurrentHolder {

    /* 创建线程 */
    private static final ThreadLocal<Integer> CURRENT_LOCAL = new ThreadLocal<>();

    /* 向线程的局部变量内写入数据 */
    public static void setCurrentId(Integer employeeId) {
        CURRENT_LOCAL.set(employeeId);
    }

    /* 获取数据 */
    public static Integer getCurrentId() {
        return CURRENT_LOCAL.get();
    }

    /* 释放内存 */
    public static void remove() {
        CURRENT_LOCAL.remove();
    }
}
