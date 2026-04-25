package cn.edu.zsc.shixun_backend.service.impl;

import cn.edu.zsc.shixun_backend.entity.Message;
import cn.edu.zsc.shixun_backend.mapper.MessageMapper;
import cn.edu.zsc.shixun_backend.service.MessageService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

@Service
public class MessageServiceImpl extends ServiceImpl<MessageMapper, Message> implements MessageService {
}