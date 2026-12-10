package com.medifarma.medicita.repository.medico;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import com.medifarma.medicita.model.medico.Medico;
import org.springframework.data.repository.query.Param;


@Repository
public interface IMedicoRepository extends JpaRepository<Medico, Integer> {

	@Query("SELECT m FROM Medico m WHERE m.id_usuario = :idUsuario")
	Medico buscarPorIdUsuario(@Param("idUsuario") Integer idUsuario);
	
}