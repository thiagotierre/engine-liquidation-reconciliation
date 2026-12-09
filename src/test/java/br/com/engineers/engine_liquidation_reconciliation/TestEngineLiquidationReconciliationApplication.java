package br.com.engineers.engine_liquidation_reconciliation;

import org.springframework.boot.SpringApplication;

public class TestEngineLiquidationReconciliationApplication {

	public static void main(String[] args) {
		SpringApplication.from(EngineLiquidationReconciliationApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
