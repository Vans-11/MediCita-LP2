package com.medifarma.medicita.repository.paciente;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.medifarma.medicita.model.paciente.Paciente;

@Repository
public interface IPacienteRepository extends JpaRepository<Paciente, Integer> {


	@Query("SELECT p FROM Paciente p WHERE p.objUsuario.id_usuario = :idUsuario")
	Paciente findByUsuarioIdUsuario(@Param("idUsuario") Integer idUsuario);
}

