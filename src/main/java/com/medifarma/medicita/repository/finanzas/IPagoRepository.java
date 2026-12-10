package com.medifarma.medicita.repository.finanzas;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.medifarma.medicita.model.finanzas.Pago;

@Repository
public interface IPagoRepository extends JpaRepository<Pago, Integer> {

	@Query("SELECT COALESCE(SUM(p.monto), 0.0) FROM Pago p")
	Double sumIngresosTotales();

	@Query("SELECT p FROM Pago p WHERE p.fecha_pago BETWEEN :inicio AND :fin")
	List<Pago> buscarPorFechas(@Param("inicio") java.time.LocalDateTime inicio,
			@Param("fin") java.time.LocalDateTime fin);

	@Query("SELECT COALESCE(SUM(p.monto), 0.0) FROM Pago p WHERE p.fecha_pago BETWEEN :inicio AND :fin")
	Double sumIngresosPorFechas(@Param("inicio") java.time.LocalDateTime inicio,
			@Param("fin") java.time.LocalDateTime fin);
	
	// Trae los pagos que coincidan con el ID del paciente logueado
		@Query("SELECT p FROM Pago p WHERE p.objCita.id_paciente = (SELECT pac.id_paciente FROM Paciente pac WHERE pac.id_usuario = :idUsuario) ORDER BY p.fecha_pago DESC")
		List<Pago> buscarPagosPorUsuario(@Param("idUsuario") Integer idUsuario);
}