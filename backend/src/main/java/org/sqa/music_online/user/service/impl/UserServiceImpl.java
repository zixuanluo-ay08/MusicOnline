package org.sqa.music_online.user.service.impl;

import cn.hutool.core.lang.Snowflake;
import cn.hutool.core.util.IdUtil;
import cn.hutool.crypto.digest.MD5;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;
import org.sqa.music_online.common.BaseContext;
import org.sqa.music_online.user.entity.User;
import org.sqa.music_online.user.mapper.UserMapper;
import org.sqa.music_online.user.service.UserService;
import org.sqa.music_online.util.JwtUtil;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, User> implements UserService {
    @Override
    public String login(String userName, String password) {
        QueryWrapper<User> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("user_name", userName);
        User findUser = this.baseMapper.selectOne(queryWrapper);
        if (findUser == null) {
            return null;
        } else {
            String newPassword = MD5.create().digestHex(password + findUser.getSalt());
            if (newPassword.equals(findUser.getPassword())) {
                Map<String, Object> claims = new HashMap<>();
                claims.put("userId", findUser.getId());
                claims.put("isAdmin",findUser.getIsAdmin());
                String token = JwtUtil.createJWT(claims);
                return token;
            } else {
                return null;
            }
        }
    }

    @Override
    public boolean register(User user) {
        QueryWrapper<User> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("user_name", user.getUserName());
        User findUser = this.baseMapper.selectOne(queryWrapper);
        if (findUser == null) {
            Snowflake snowflake = IdUtil.getSnowflake(1,1);
            user.setId(snowflake.nextId());
            String salt = (int) (Math.random() * 100000 + 1) + "";
            user.setSalt(salt);
            user.setPassword(MD5.create().digestHex(user.getPassword() + salt));
            user.setCreateDate(new Date());
            this.baseMapper.insert(user);
            return true;
        } else {
            return false;
        }
    }

    @Override
    public User checkUser() {
        Long userId = BaseContext.getUserIdThreadLocal();
        User user = this.baseMapper.selectById(userId);
        return user;
    }
}
