package com;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan(basePackages = {"com.dao"})
public class SpringbootSchemaApplication {

	public static void main(String[] args) {
		SpringApplication.run(SpringbootSchemaApplication.class, args);
//        TODO 启动打开默认浏览器访问（添加以下代码）
		try {
			Runtime.getRuntime().exec("cmd /c start http://localhost:8080/springbootXX15T/front/index.html");
		} catch (Exception e) {
			e.printStackTrace();
		}

	}

}
