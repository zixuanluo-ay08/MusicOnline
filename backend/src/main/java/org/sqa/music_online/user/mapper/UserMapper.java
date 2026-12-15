package org.sqa.music_online.user.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.sqa.music_online.user.entity.User;

@Mapper
public interface UserMapper extends BaseMapper<User> {

}
