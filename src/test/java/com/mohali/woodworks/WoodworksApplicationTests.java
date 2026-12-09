package com.mohali.woodworks;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest(properties = {
		"ADMIN_PASSWORD=test",
		"spring.datasource.url=jdbc:h2:mem:testdb"
})
class WoodworksApplicationTests {

	@Test
	void contextLoads() {
	}

}
