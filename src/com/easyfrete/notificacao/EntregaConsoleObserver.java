package com.easyfrete.notificacao;

import com.easyfrete.entrega.Entrega;

public class EntregaConsoleObserver implements EntregaObserver {

	@Override
	public void atualizar(Entrega entrega) {
		System.out.println(
			"Entrega atualizada: " + entrega.getStatus()
		);
	}
}
