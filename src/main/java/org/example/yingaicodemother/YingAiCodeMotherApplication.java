package org.example.yingaicodemother;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("org.example.yingaicodemother.genresult.mapper")//其实可以在每个 Mapper 接口上显式标注 @Mapper来替换这个注解
public class YingAiCodeMotherApplication {

    public static void main(String[] args) {
        SpringApplication.run(YingAiCodeMotherApplication.class, args);
    }

}
