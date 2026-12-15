package org.sqa.music_online.ad.service.Impl;

import cn.hutool.core.lang.Snowflake;
import cn.hutool.core.util.IdUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;
import org.sqa.music_online.ad.entity.Ad;
import org.sqa.music_online.ad.mapper.AdMapper;
import org.sqa.music_online.ad.result.AdResult;
import org.sqa.music_online.ad.service.AdService;
import org.sqa.music_online.common.BaseContext;

import java.util.List;

@Service
public class AdServiceImpl extends ServiceImpl<AdMapper, Ad> implements AdService {
    @Override
    public List<Ad> getAdList() {
        QueryWrapper<Ad> queryWrapper = new QueryWrapper<>();
        List<Ad> list = this.baseMapper.selectList(queryWrapper);
        return list;
    }

    @Override
    public List<AdResult> getListByAdmin() {
        Integer isAdmin = BaseContext.getIsAdminThreadLocal();
        if (isAdmin == 0) {
            return List.of();
        }
        List<AdResult> list = this.baseMapper.getList();
        return list;
    }

    @Override
    public boolean deleteById(String id) {
        int row = this.baseMapper.deleteById(id);
        return row == 1;
    }

    @Override
    public boolean addItem(Ad ad) {
        Snowflake snowflake = IdUtil.getSnowflake(1, 1);
        ad.setId(snowflake.nextId());
        int row = this.baseMapper.insert(ad);
        return row == 1;
    }

    @Override
    public AdResult getDetailById(String id) {
        AdResult adResult = this.baseMapper.getDetailById(id);
        return adResult;
    }

    @Override
    public boolean editItem(Ad ad) {
        int row = this.baseMapper.updateById(ad);
        return row == 1;
    }
}
