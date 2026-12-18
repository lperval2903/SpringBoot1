package org.iesbelen.modelo;

import java.math.BigDecimal;
import java.time.LocalDate;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Pedido {

	private int id;
	private LocalDate fecha;
	private BigDecimal total;
	private long clienteId;
	private String nombreCliente;
}
