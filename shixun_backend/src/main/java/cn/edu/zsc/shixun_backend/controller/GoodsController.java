package cn.edu.zsc.shixun_backend.controller;

import cn.edu.zsc.shixun_backend.entity.Goods;
import cn.edu.zsc.shixun_backend.service.GoodsService;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/goods")
public class GoodsController {

    @Autowired
    private GoodsService goodsService;

    // 查询全部商品
    @GetMapping("/list")
    public List<Goods> list() {
        return goodsService.list();
    }

    // 关键词搜索
    @GetMapping("/search")
    public List<Goods> search(String goodsName) {
        QueryWrapper<Goods> wrapper = new QueryWrapper<>();
        wrapper.like("goods_name", goodsName);
        return goodsService.list(wrapper);
    }
}