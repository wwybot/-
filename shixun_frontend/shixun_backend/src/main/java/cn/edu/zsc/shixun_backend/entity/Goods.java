package cn.edu.zsc.shixun_backend.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@TableName("goods")
public class Goods {
    @TableId(type = IdType.AUTO)
    private Integer goodsId;
    private Integer userId;
    private Integer categoryId;
    private String goodsName;
    private BigDecimal price;
    private String oldDegree;
    private String goodsDesc;
    private Integer goodsStatus;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
}