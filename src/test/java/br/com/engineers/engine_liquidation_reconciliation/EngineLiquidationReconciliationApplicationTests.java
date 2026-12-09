package br.com.engineers.engine_liquidation_reconciliation;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;

@Import(TestcontainersConfiguration.class)
@SpringBootTest
class EngineLiquidationReconciliationApplicationTests {

	@Test
	void contextLoads() {
	}

}
