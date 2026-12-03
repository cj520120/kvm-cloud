package cn.ruiyun.cloud.management.util;

/**
 * @author chenjun
 */
public class CacheKeyUtil {


    public static String getGlobalLockKey() {
        return "Cloud.Lock";
    }



    public static String getHostLastKeepKey(long hostId) {
        return "Cloud.Host.Keep." + hostId;
    }

    public static String getHostConnectionKey(long hostId) {
        return "Cloud.Host.Connection." + hostId;
    }

    public static String getUserToken(Long userId) {
        return "User.Token." + userId;
    }

    public static String getTokenUser(String token) {
        return "User.Token." + token;
    }

    public static String getUserInfo(Long userId) {
        return "User.Info." + userId;
    }

    public static String getGuestGraphicsToken(String token) {
        return "Guest.Graphics." + token;
    }

    public static String getSshDownloadKey(String token) {
        return "SSH.Download." + token;
    }
}
