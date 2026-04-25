package cn.edu.zsc.shixun_backend.service.impl;

import cn.edu.zsc.shixun_backend.entity.User;
import cn.edu.zsc.shixun_backend.mapper.UserMapper;
import cn.edu.zsc.shixun_backend.service.UserService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, User> implements UserService {

    @Override
    public User login(String phone, String password) {
        return lambdaQuery().eq(User::getPhone, phone).eq(User::getPassword, password).one();
    }

    @Override
    public User register(String phone, String password) {
        User user = new User();
        user.setPhone(phone);
        user.setPassword(password);
        save(user);
        return user;
    }
}