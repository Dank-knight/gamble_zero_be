package com.dank_knight_and_tech.gamble_zero_be;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;

@Import(TestcontainersConfiguration.class)
@SpringBootTest
class GambleZeroBeApplicationTests {

	@Test
	void contextLoads() {
	}

}
