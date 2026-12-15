package org.sqa.music_online.vinyl.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.sqa.music_online.common.ResponseData;
import org.sqa.music_online.user.entity.User;
import org.sqa.music_online.user.service.UserService;
import org.sqa.music_online.vinyl.entity.Vinyl;
import org.sqa.music_online.vinyl.result.VinylResult;
import org.sqa.music_online.vinyl.service.VinylService;

import java.util.List;

@Controller
@RequestMapping("/vinyl")
public class VinylController {

    @Autowired
    private VinylService vinylService;

    @GetMapping("/list")
    @ResponseBody
    public ResponseData list(String condition) {
        List<VinylResult> list = vinylService.getVinylList(condition);
        return ResponseData.success(list);
    }

    @PostMapping("/getListByUserId")
    @ResponseBody
    public ResponseData getListByUserId() {
        List<VinylResult> list = vinylService.getListByUserId();
        return ResponseData.success(list);
    }

    @PostMapping("/deleteById")
    @ResponseBody
    public ResponseData deleteById(String id) {
        boolean flag = vinylService.deleteById(id);
        if (flag) {
            return ResponseData.success();
        }
        return ResponseData.error(204, "删除失败");
    }

    @PostMapping("/addItem")
    @ResponseBody
    public ResponseData addItem(Vinyl vinyl) {
        boolean flag = vinylService.addItem(vinyl);
        if (flag) {
            return ResponseData.success();
        }
        return ResponseData.error(205, "添加失败");
    }

    @PostMapping("/getById")
    @ResponseBody
    public ResponseData getById(String id) {
        VinylResult vinylResult = vinylService.getDetailById(id);
        return ResponseData.success(vinylResult);
    }

    @PostMapping("/editItem")
    @ResponseBody
    public ResponseData editItem(Vinyl vinyl) {
        boolean flag = vinylService.editItem(vinyl);
        if (flag) {
            return ResponseData.success();
        }
        return ResponseData.error(206, "修改失败");
    }
}
