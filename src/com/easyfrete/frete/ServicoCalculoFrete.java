package com.easyfrete.frete;

import com.easyfrete.entrega.Entrega;

public class ServicoCalculoFrete {
	
	public double calcular(Entrega entrega, CalculoFrete estrategia) {
		double valor = estrategia.calcular(entrega);
		entrega.setValorFrete(valor);
		
		return valor;
	}
}
