package org.iesbelen.dao;

import java.util.List;

import org.iesbelen.modelo.Pedido;

public interface PedidosDAO {

	public List<Pedido> getPedidosByComercial(int idComercial);
}
