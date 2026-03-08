package com.sky.context;

public class BaseContext {

//    这里BaseContext类的作用是提供一个线程安全的方式来存储和获取当前用户的ID。
//    通过使用ThreadLocal，
//    我们可以确保每个线程都有自己的独立变量副本，从而避免了多线程环境下的数据冲突问题。
//    通过使用ThreadLocal，我们可以在不同的线程中存储和访问当前用户的ID，而不会互相干扰。
//    这对于处理并发请求非常重要，尤其是在Web应用程序中，每个请求通常会在一个独立的线程中处理。

    public static ThreadLocal<Long> threadLocal = new ThreadLocal<>();
    public static void setCurrentId(Long id) {
        threadLocal.set(id);
    }

    public static Long getCurrentId() {
        return threadLocal.get();
    }

    public static void removeCurrentId() {
        threadLocal.remove();
    }

}
