package cn.edu.zsc.shixun_backend.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@TableName("message")
public class Message {
    @TableId(type = IdType.AUTO)
    private Integer msgId;
    private Integer sendUserId;
    private Integer recvUserId;
    private String msgContent;
    private LocalDateTime sendTime;
    private Integer isRead;
}