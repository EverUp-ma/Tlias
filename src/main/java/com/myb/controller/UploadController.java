package com.myb.controller;

import com.myb.pojo.Result;
import com.myb.utils.AliyunOSSOperator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.Flow;

/**
 * 负责接收用户上传的文件并存储到指定目录
 * */


@RestController
public class UploadController {

    /*================= 图片上传本地存储方案  -- 不推荐使用 =================*/
    /*@PostMapping("/upload")
    public Result upload(String name, Integer age, MultipartFile file) throws IOException {
        *//* 获取上传文件的原始名字 *//*
        String originalName = file.getOriginalFilename();

        *//* 获取文件后缀、生成随机文件名称并拼接为新id *//*
        assert originalName != null;
        String extension = originalName.substring(originalName.lastIndexOf("."));
        String newFileName = UUID.randomUUID().toString() + extension;
        *//* 设置保存路径 *//*
        File savePath = new File("D:/Image/" + newFileName);
        *//* 保存文件 *//*
        file.transferTo(savePath);
        return Result.success();
    }*/

    /*================= 图片上传阿里云OSS存储方案  -- 推荐使用 =================*/
    @Autowired
    private AliyunOSSOperator aliyunOSSOperator;
    @PostMapping("/upload")
    public Result upload(MultipartFile file) throws Exception {
        String url = aliyunOSSOperator.upload(file.getBytes(), Objects.requireNonNull(file.getOriginalFilename()));
        return Result.success(url);
    }
}
