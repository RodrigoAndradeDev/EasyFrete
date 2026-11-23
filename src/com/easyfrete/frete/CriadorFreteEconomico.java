package com.easyfrete.frete;

public class CriadorFreteEconomico extends CriadorCalculoFrete {
	
	@Override
	public CalculoFrete criarCalculoFrete() {
		return new FreteEconomico();
	}
}
