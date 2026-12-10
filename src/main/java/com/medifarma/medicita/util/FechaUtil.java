package com.medifarma.medicita.util;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Utilidad centralizada para formateo de fechas.
 * Antes este mismo patrón (DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm"))
 * estaba duplicado en varios controllers (AdminFinanzasController,
 * AdminDonacionController, AdminCitaController, PacienteEstadoCuentaController).
 */
public class FechaUtil {

	private static final DateTimeFormatter FORMATO_FECHA_HORA = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
	private static final DateTimeFormatter FORMATO_FECHA_CORTA = DateTimeFormatter.ofPattern("dd MMM");

	private FechaUtil() {
		// Clase de utilidad, no instanciable.
	}

	/**
	 * Formatea una fecha/hora como "dd/MM/yyyy HH:mm".
	 * Devuelve "-" si la fecha es null (mismo comportamiento que tenían los controllers).
	 */
	public static String formatearFechaHora(LocalDateTime fecha) {
		return fecha != null ? fecha.format(FORMATO_FECHA_HORA) : "-";
	}

	/**
	 * Formatea una fecha corta como "dd MMM" (usado en el dashboard del paciente
	 * para mostrar la próxima cita, ej. "21 jun"). Recibe LocalDate porque
	 * Horario.getFecha() devuelve LocalDate.
	 */
	public static String formatearFechaCorta(LocalDate fecha) {
		return fecha.format(FORMATO_FECHA_CORTA);
	}
}
