package org.sqa.music_online.ad.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.sqa.music_online.ad.entity.Ad;
import org.sqa.music_online.ad.result.AdResult;
import org.sqa.music_online.ad.service.AdService;
import org.sqa.music_online.common.ResponseData;

import java.util.List;

@Controller
@RequestMapping("/ad")
public class AdController {
    @Autowired
    private AdService adService;

    /**
     * 首页刷广告列表的接口
     *
     * @return
     */
    @GetMapping("/list")
    @ResponseBody
    public ResponseData list() {
        List<Ad> list = adService.getAdList();
        return ResponseData.success(list);
    }


    @PostMapping("/getListByAdmin")
    @ResponseBody
    public ResponseData getListByAdmin() {
        List<AdResult> list = adService.getListByAdmin();
        return ResponseData.success(list);
    }

    @PostMapping("/deleteById")
    @ResponseBody
    public ResponseData deleteById(String id) {
        boolean flag = adService.deleteById(id);
        if (flag) {
            return ResponseData.success();
        }
        return ResponseData.error(204, "删除失败");
    }

    @PostMapping("/addItem")
    @ResponseBody
    public ResponseData addItem(Ad ad) {
        boolean flag = adService.addItem(ad);
        if (flag) {
            return ResponseData.success();
        }
        return ResponseData.error(205, "添加失败");
    }

    @PostMapping("/getById")
    @ResponseBody
    public ResponseData getById(String id) {
        AdResult adResult = adService.getDetailById(id);
        return ResponseData.success(adResult);
    }

    @PostMapping("/editItem")
    @ResponseBody
    public ResponseData editItem(Ad ad) {
        boolean flag = adService.editItem(ad);
        if (flag) {
            return ResponseData.success();
        }
        return ResponseData.error(206, "修改失败");
    }
}
