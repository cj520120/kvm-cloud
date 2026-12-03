package cn.ruiyun.cloud.management.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;


/**
 * 用户实体类
 *
 * @author chenjun
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserModel {

    /**
     * userId
     */
    private long userId;
    /**
     * 用户名
     */
    private String userName;
    /**
     * 登录方式
     */
    private long loginType;
    /**
     * 用户类型
     */
    private long userType;
    /**
     * 登录名
     */
    private String loginName;
    /**
     * 状态
     */
    private short userStatus;
    /**
     * 注册时间
     */
    private Date registerTime;
}