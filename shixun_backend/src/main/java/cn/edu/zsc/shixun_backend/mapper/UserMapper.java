package cn.edu.zsc.shixun_backend.mapper;

import cn.edu.zsc.shixun_backend.entity.User;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface UserMapper extends BaseMapper<User> {
}