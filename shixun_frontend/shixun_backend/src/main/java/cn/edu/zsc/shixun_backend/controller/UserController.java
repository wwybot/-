package cn.edu.zsc.shixun_backend.controller;

import cn.edu.zsc.shixun_backend.common.Result;
import cn.edu.zsc.shixun_backend.dto.LoginRequest;
import cn.edu.zsc.shixun_backend.entity.User;
import cn.edu.zsc.shixun_backend.service.AuthService;
import cn.edu.zsc.shixun_backend.service.UserService;
import cn.edu.zsc.shixun_backend.vo.LoginVO;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    private UserService userService;

    @Autowired
    private AuthService authService;

    /**
     * 演示登录：仅账号与密码均为 123456 时成功。
     * 请求体 JSON：{ "account": "123456", "password": "123456" }
     */
    @PostMapping("/login")
    public Result<LoginVO> login(@RequestBody LoginRequest request) {
        LoginVO vo = authService.login(request);
        if (vo == null) {
            return Result.fail(401, "账号或密码错误");
        }
        return Result.ok(vo);
    }

    /**
     * 根据 token 获取当前登录信息（前端进入系统后可调用）。
     * 请求头：Authorization: Bearer {token}
     */
    @GetMapping("/me")
    public Result<LoginVO> me(HttpServletRequest request) {
        String token = resolveBearerToken(request);
        LoginVO vo = authService.verifyToken(token);
        if (vo == null) {
            return Result.fail(401, "未登录或登录已过期");
        }
        return Result.ok(vo);
    }

    /**
     * 退出登录，使 token 失效。
     */
    @PostMapping("/logout")
    public Result<Void> logout(HttpServletRequest request) {
        String token = resolveBearerToken(request);
        authService.logout(token);
        return Result.ok(null);
    }

    /**
     * 按手机号 + 密码查库登录（与演示账号无关，保留原能力）。
     */
    @PostMapping("/login/db")
    public Object loginDb(@RequestParam String phone, @RequestParam String password) {
        User user = userService.login(phone, password);
        return user != null ? user : "账号或密码错误";
    }

    @PostMapping("/register")
    public Object register(String phone, String password) {
        return userService.register(phone, password);
    }

    @PostMapping("/update")
    public Object update(@RequestBody User user) {
        userService.updateById(user);
        return "修改成功";
    }

    private static String resolveBearerToken(HttpServletRequest request) {
        String h = request.getHeader("Authorization");
        if (h == null || !h.regionMatches(true, 0, "Bearer ", 0, 7)) {
            return null;
        }
        return h.substring(7).trim();
    }
}
