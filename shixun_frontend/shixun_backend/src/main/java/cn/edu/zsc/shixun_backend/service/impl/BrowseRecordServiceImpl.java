package cn.edu.zsc.shixun_backend.service.impl;

import cn.edu.zsc.shixun_backend.entity.BrowseRecord;
import cn.edu.zsc.shixun_backend.mapper.BrowseRecordMapper;
import cn.edu.zsc.shixun_backend.service.BrowseRecordService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

@Service
public class BrowseRecordServiceImpl extends ServiceImpl<BrowseRecordMapper, BrowseRecord> implements BrowseRecordService {
}