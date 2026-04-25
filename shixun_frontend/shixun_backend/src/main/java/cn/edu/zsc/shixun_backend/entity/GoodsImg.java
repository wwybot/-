package cn.edu.zsc.shixun_backend.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

@Data
@TableName("goods_img")
public class GoodsImg {
    @TableId(type = IdType.AUTO)
    private Integer imgId;
    private Integer goodsId;
    private String imgUrl;
    private Integer sort;
}