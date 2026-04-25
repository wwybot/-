package cn.edu.zsc.shixun_backend.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@TableName("browse_record")
public class BrowseRecord {
    @TableId(type = IdType.AUTO)
    private Integer recordId;
    private Integer userId;
    private Integer goodsId;
    private LocalDateTime browseTime;
}