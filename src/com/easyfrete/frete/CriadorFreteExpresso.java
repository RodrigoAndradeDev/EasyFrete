package com.easyfrete.frete;

public class CriadorFreteExpresso extends CriadorCalculoFrete {
	
	@Override
	public CalculoFrete criarCalculoFrete() {
		return new FreteExpresso();
	}
}
