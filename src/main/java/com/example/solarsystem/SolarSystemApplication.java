// 后端代码 - Spring Boot应用
// 文件: SolarSystemApplication.java

package com.example.solarsystem;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@SpringBootApplication
public class SolarSystemApplication {

    public static void main(String[] args) {
        SpringApplication.run(SolarSystemApplication.class, args);
    }
}

@Controller
class SolarSystemController {
    
    @GetMapping("/")
    public String index() {
        return "solar-system";
    }
}