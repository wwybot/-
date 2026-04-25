package cn.edu.zsc.shixun_backend.service;

import cn.edu.zsc.shixun_backend.entity.User;
import com.baomidou.mybatisplus.extension.service.IService;

public interface UserService extends IService<User> {
    User login(String phone, String password);
    User register(String phone, String password);
}