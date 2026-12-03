package cn.ruiyun.cloud.management.util;

public class HostRole {
    public static final long MASTER = 1;
    public static final long WORK = 1 << 1;
    /**
     * 不指定
     */
    public static final long NONE = 0x0;

    public static boolean isMaster(long role) {
        return (role & MASTER) == MASTER;
    }

    public static boolean hasRole(long role, long checkRole) {
        return (role & checkRole) == checkRole;
    }
}
