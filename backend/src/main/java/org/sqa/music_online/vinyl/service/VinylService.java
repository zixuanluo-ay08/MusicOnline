package org.sqa.music_online.vinyl.service;

import com.baomidou.mybatisplus.extension.service.IService;
import org.sqa.music_online.vinyl.entity.Vinyl;
import org.sqa.music_online.vinyl.result.VinylResult;

import java.util.List;

public interface VinylService extends IService<Vinyl> {
    List<VinylResult> getVinylList(String condition);

    List<VinylResult> getListByUserId();

    boolean deleteById(String id);

    boolean addItem(Vinyl vinyl);

    VinylResult getDetailById(String id);

    boolean editItem(Vinyl vinyl);
}
