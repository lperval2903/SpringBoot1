package org.iesbelen.dao;

import java.util.List;

import lombok.AllArgsConstructor;
import org.iesbelen.modelo.Pedido;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
@AllArgsConstructor
public class PedidosDAOImpl implements PedidosDAO {

	private JdbcTemplate jdbcTemplate;

	@Override
	public List<Pedido> getPedidosByComercial(int idComercial) {
		String sql = """
				SELECT p.id, p.fecha, p.total, c.id AS cliente_id,
				       CONCAT_WS(' ', c.nombre, c.apellido1, c.apellido2) AS nombre_cliente
				FROM pedido p
				JOIN cliente c ON p.id_cliente = c.id
				WHERE p.id_comercial = ?
				""";

		return jdbcTemplate.query(sql, (rs, rowNum) -> new Pedido(
				rs.getInt("id"),
				rs.getDate("fecha").toLocalDate(),
				rs.getBigDecimal("total"),
				rs.getLong("cliente_id"),
				rs.getString("nombre_cliente")), idComercial);
	}
}
