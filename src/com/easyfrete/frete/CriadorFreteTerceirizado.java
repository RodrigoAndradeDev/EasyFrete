package com.easyfrete.frete;

import com.easyfrete.integracao.FreteTerceirizadoAdapter;
import com.easyfrete.integracao.ServicoExternoFrete;

public class CriadorFreteTerceirizado extends CriadorCalculoFrete {
	
	@Override
	public CalculoFrete criarCalculoFrete() {
		ServicoExternoFrete externo = new ServicoExternoFrete();
		return new FreteTerceirizadoAdapter(externo);
	}
}
