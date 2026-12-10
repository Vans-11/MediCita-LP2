package com.medifarma.medicita.repository.finanzas;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.medifarma.medicita.model.finanzas.Donacion;

@Repository
public interface IDonacionRepository extends JpaRepository<Donacion, Integer> {

	@Query("SELECT COALESCE(SUM(d.monto), 0.0) FROM Donacion d")
	Double sumDonacionesTotales();

	@Query("SELECT u.nombre, u.apellido, SUM(d.monto) FROM Donacion d JOIN d.objUsuario u GROUP BY u.nombre, u.apellido ORDER BY SUM(d.monto) DESC")
	List<Object[]> rankingMedicosDonaciones();

	@Query("SELECT d FROM Donacion d WHERE d.id_usuario = :idUsuario ORDER BY d.fecha_donacion DESC")
	List<Donacion> buscarDonacionesPorUsuario(@Param("idUsuario") Integer idUsuario);

	@Query("SELECT COALESCE(SUM(d.monto), 0.0) FROM Donacion d WHERE d.id_usuario = :idUsuario")
	Double sumDonacionesPorUsuario(@Param("idUsuario") Integer idUsuario);
}