package org.sqa.music_online.vinyl.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.springframework.stereotype.Service;
import org.sqa.music_online.vinyl.entity.Vinyl;
import org.sqa.music_online.vinyl.result.VinylResult;

import java.util.List;

@Mapper
public interface VinylMapper extends BaseMapper<Vinyl> {
    @Select("select * from vinyl where user_id=#{userId} order by create_date desc")
    List<VinylResult> getListByUserId(Long userId);

    @Select("select * from vinyl where id = #{id}")
    VinylResult getDetailById(String id);

    @Select("select * from vinyl where title like CONCAT('%',#{condition},'%') or artist like CONCAT('%',#{condition},'%') or intro like CONCAT('%',#{condition},'%') or type like CONCAT('%',#{condition},'%')")
    List<VinylResult> getList(String condition);
}
