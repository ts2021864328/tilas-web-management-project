package com.itheima.controller;

import com.itheima.pojo.Result;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.UUID;

@Slf4j
@RestController
public class UploadController {

    @PostMapping("/upload")
    public Result upload(String name, Integer age, MultipartFile file) throws IOException { //MultipartFile来接收file参数，并存放在临时目录，请求完毕后就删除（无法保存）
                                                                       // 能接收文件名和文件本身，防止出现只接收文件名的情况

        log.info("接收参数: {}, {}, {}", name, age, file);

        //获得原始文件的扩展名(.png .jpg)
        String extension = file.getOriginalFilename().substring(file.getOriginalFilename().lastIndexOf("."));
        //用UUID随机生成新的文件名,并拼接上原始文件的扩展名(.png .jpg)
        String newFileName = UUID.randomUUID().toString() + extension;
        //保存文件到C盘，并用UUID命名, 如e216ab8c-2f76-4a55-95c3-1a0f177aad75.jpg
        file.transferTo(new File("C:/images/" + newFileName ));
        return Result.success();
    }
}
