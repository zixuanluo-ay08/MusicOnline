package org.sqa.music_online.ad.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.sqa.music_online.ad.entity.Ad;
import org.sqa.music_online.ad.result.AdResult;

import java.util.List;

@Mapper
public interface AdMapper extends BaseMapper<Ad> {

    @Select("select * from ad")
    List<AdResult> getList();

    @Select("select * from ad where id=#{id}")
    AdResult getDetailById(String id);
}
