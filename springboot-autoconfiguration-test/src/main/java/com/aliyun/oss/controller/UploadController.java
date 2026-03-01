package com.aliyun.oss.controller;

import com.aliyun.oss.AliyunOSSOperator;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.UUID;

@Slf4j
@Controller
public class UploadController {

    @Autowired
    private AliyunOSSOperator aliyunOSSOperator;

    @PostMapping("/upload")
    @ResponseBody // 由于返回了url，spring mvc默认会将其当作视图来解析，但是我们只需要原始字符串，利用ResponseBody直接将其作为HTTP响应体
    public String upload(MultipartFile file){
        log.info("上传文件: {}", file);
        if (!file.isEmpty()){
            // 生成唯一文件名
            String originalFilename = file.getOriginalFilename();
            String extName = originalFilename.substring(originalFilename.lastIndexOf("."));
            String uniqueFileName = UUID.randomUUID().toString().replace("-", "") + extName;

            // 上传文件
            try {
                String url = aliyunOSSOperator.upload(file.getBytes(), uniqueFileName);
                log.info("上传文件成功，返回url为: {}", url);
                return url;
            } catch (IOException e) {
                e.printStackTrace(System.out);
                return "upload failure";
            }
        }
        return "the file is allowed to be empty";
    }
}
