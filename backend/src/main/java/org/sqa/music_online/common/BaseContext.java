package org.sqa.music_online.common;

public class BaseContext {
    public static ThreadLocal<Long> userIdThreadLocal = new ThreadLocal<>();
    public static ThreadLocal<Integer> isAdminThreadLocal = new ThreadLocal<>();

    public static void setUserIdThreadLocal(Long userId) {
        userIdThreadLocal.set(userId);
    }

    public static Long getUserIdThreadLocal() {
        return userIdThreadLocal.get();
    }

    public static Integer getIsAdminThreadLocal() {
        return isAdminThreadLocal.get();

    }

    public static void setIsAdminThreadLocal(Integer isAdmin) {
        BaseContext.isAdminThreadLocal.set(isAdmin);
    }

    public static void remove() {
        userIdThreadLocal.remove();
        isAdminThreadLocal.remove();
    }
}
