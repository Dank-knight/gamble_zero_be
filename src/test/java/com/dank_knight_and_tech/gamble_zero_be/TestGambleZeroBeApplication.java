package com.dank_knight_and_tech.gamble_zero_be;

import org.springframework.boot.SpringApplication;

public class TestGambleZeroBeApplication {

	public static void main(String[] args) {
		SpringApplication.from(GambleZeroBeApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
