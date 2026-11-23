package com.easyfrete.frete;

public class CriadorFreteAgendado extends CriadorCalculoFrete {
	
	@Override
	public CalculoFrete criarCalculoFrete() {
		return new FreteAgendado();
	}
}
