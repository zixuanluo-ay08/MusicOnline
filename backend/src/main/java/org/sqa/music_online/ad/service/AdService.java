package org.sqa.music_online.ad.service;

import com.baomidou.mybatisplus.extension.service.IService;
import org.sqa.music_online.ad.entity.Ad;
import org.sqa.music_online.ad.result.AdResult;

import java.util.List;

public interface AdService extends IService<Ad> {
    List<Ad> getAdList();

    List<AdResult> getListByAdmin();

    boolean deleteById(String id);

    boolean addItem(Ad ad);

    AdResult getDetailById(String id);

    boolean editItem(Ad ad);
}
