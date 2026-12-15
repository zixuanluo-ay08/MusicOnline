package org.sqa.music_online.vinyl.service.impl;

import cn.hutool.core.lang.Snowflake;
import cn.hutool.core.util.IdUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.sqa.music_online.common.BaseContext;
import org.sqa.music_online.vinyl.entity.Vinyl;
import org.sqa.music_online.vinyl.mapper.VinylMapper;
import org.sqa.music_online.vinyl.result.VinylResult;
import org.sqa.music_online.vinyl.service.VinylService;

import java.util.Date;
import java.util.List;

@Service
public class VinylServiceImpl extends ServiceImpl<VinylMapper, Vinyl> implements VinylService {
    @Resource
    private VinylMapper vinylMapper;
    @Override
    public List<VinylResult> getVinylList(String condition) {
        List<VinylResult> list = vinylMapper.getList(condition);
        return list;
    }

    @Override
    public List<VinylResult> getListByUserId() {
        Long userId = BaseContext.getUserIdThreadLocal();
        Integer isAdmin = BaseContext.getIsAdminThreadLocal();
        List<VinylResult> list;
        if (isAdmin == 0){
            list = vinylMapper.getListByUserId(userId);
        }else {
            list = vinylMapper.getList("");
        }
        return list;
    }

    @Override
    public boolean deleteById(String id) {
        int row = this.baseMapper.deleteById(id);
        return row ==1;
    }

    @Override
    public boolean addItem(Vinyl vinyl) {
        Snowflake snowflake = IdUtil.getSnowflake(1,1);
        vinyl.setId(snowflake.nextId());
        vinyl.setCreateDate(new Date());
        Long userId = BaseContext.getUserIdThreadLocal();
        vinyl.setUserID(userId);
        int row = this.baseMapper.insert(vinyl);
        return row == 1;
    }

    @Override
    public VinylResult getDetailById(String id) {
        VinylResult vinylResult = vinylMapper.getDetailById(id);
        return vinylResult;
    }

    @Override
    public boolean editItem(Vinyl vinyl) {
        Integer isAdmin = BaseContext.getIsAdminThreadLocal();
        if (isAdmin == 0){
            Long userId = BaseContext.getUserIdThreadLocal();
            vinyl.setUserID(userId);
        }
        int row = this.baseMapper.updateById(vinyl);
        return row == 1;
    }

}
