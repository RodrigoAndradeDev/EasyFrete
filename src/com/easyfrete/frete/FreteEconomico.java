package com.easyfrete.frete;

import com.easyfrete.entrega.Entrega;

public class FreteEconomico implements CalculoFrete {

	@Override
	public double calcular(Entrega entrega) {
		return entrega.getPeso() * 2.0
			+ entrega.getDistancia() * 0.1;
	}
}
