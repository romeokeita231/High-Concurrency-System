package com.rom.hc_system;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("com.rom.hc_system.mapper")
public class HcSystemApplication {

	public static void main(String[] args) {
		SpringApplication.run(HcSystemApplication.class, args);
	}

}
