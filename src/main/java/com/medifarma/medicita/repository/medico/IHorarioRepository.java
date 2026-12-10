package com.medifarma.medicita.repository.medico;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.medifarma.medicita.model.medico.Horario;

import jakarta.transaction.Transactional;

@Repository
public interface IHorarioRepository extends JpaRepository<Horario, Integer> {

	@Query("SELECT h FROM Horario h WHERE h NOT IN (SELECT c.objHorario FROM Cita c WHERE c.estado <> 'CANCELADA') ORDER BY h.fecha ASC, h.hora_inicio ASC")
	List<Horario> findHorariosDisponibles();

	@Modifying
	@Transactional
	@Query("DELETE FROM Horario h WHERE h.fecha < :hoy AND h.id_horario NOT IN (SELECT c.id_horario FROM Cita c)")
	void limpiarHorariosAntiguos(@Param("hoy") java.time.LocalDate hoy);

	@Query("SELECT h FROM Horario h WHERE h.id_medico = :idMedico AND h.fecha >= CURRENT_DATE AND h.id_horario NOT IN (SELECT c.id_horario FROM Cita c WHERE c.estado IN ('PENDIENTE', 'RESERVA', 'ATENDIDA')) ORDER BY h.fecha ASC, h.hora_inicio ASC")
	List<Horario> findHorariosDisponiblesPorMedico(@Param("idMedico") Integer idMedico);
}