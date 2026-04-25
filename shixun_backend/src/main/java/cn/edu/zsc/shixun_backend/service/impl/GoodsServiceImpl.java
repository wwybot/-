package cn.edu.zsc.shixun_backend.service.impl;

import cn.edu.zsc.shixun_backend.entity.Goods;
import cn.edu.zsc.shixun_backend.mapper.GoodsMapper;
import cn.edu.zsc.shixun_backend.service.GoodsService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

@Service
public class GoodsServiceImpl extends ServiceImpl<GoodsMapper, Goods> implements GoodsService {
}