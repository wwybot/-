package cn.edu.zsc.shixun_backend.service;

import cn.edu.zsc.shixun_backend.dto.LoginRequest;
import cn.edu.zsc.shixun_backend.vo.LoginVO;

public interface AuthService {

    /**
     * 仅允许演示账号 123456 / 123456，成功则签发 token。
     */
    LoginVO login(LoginRequest request);

    /**
     * 校验 token，无效或过期返回 null。
     */
    LoginVO verifyToken(String token);

    void logout(String token);
}
