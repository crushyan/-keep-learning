package com.hmdp.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.hmdp.dto.LoginFormDTO;
import com.hmdp.dto.Result;
import com.hmdp.entity.User;

import javax.servlet.http.HttpSession;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author 虎哥
 * @since 2021-12-22
 */
public interface IUserService extends IService<User> {

    /**
     * 假发送短信验证码：生成后存入 Session，仅打印日志，不返回给前端
     */
    Result sendCode(String phone, HttpSession session);

    /**
     * 短信验证码登录（未注册则自动注册），登录态存入 Session
     */
    Result login(LoginFormDTO loginForm, HttpSession session);

    /**
     * 退出登录：销毁 Session
     */
    Result logout(HttpSession session);
}
