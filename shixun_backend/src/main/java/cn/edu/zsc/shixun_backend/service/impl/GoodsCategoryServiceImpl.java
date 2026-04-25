package cn.edu.zsc.shixun_backend.service.impl;

import cn.edu.zsc.shixun_backend.entity.GoodsCategory;
import cn.edu.zsc.shixun_backend.mapper.GoodsCategoryMapper;
import cn.edu.zsc.shixun_backend.service.GoodsCategoryService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

@Service
public class GoodsCategoryServiceImpl extends ServiceImpl<GoodsCategoryMapper, GoodsCategory> implements GoodsCategoryService {
}