package org.sqa.music_online.user.service;

import com.baomidou.mybatisplus.extension.service.IService;
import org.sqa.music_online.user.entity.User;

public interface UserService extends IService<User> {
    String login(String userName,String password);
    boolean register(User user);

    User checkUser();
}
