package com.easyfrete.notificacao;

import com.easyfrete.entrega.Entrega;

public interface EntregaObserver {

	void atualizar(Entrega entrega);
}
