package com.liviu.demo;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.TestPropertySource;

@SpringBootTest
@TestPropertySource(properties = {
		"sensor.temperature.port=23344",
		"sensor.humidity.port=23355"
})
class DemoApplicationTests {

	@Test
	void contextLoads() {
	}

}
