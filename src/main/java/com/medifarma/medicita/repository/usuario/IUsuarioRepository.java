package com.medifarma.medicita.repository.usuario;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.medifarma.medicita.model.usuario.Usuario;

@Repository
public interface IUsuarioRepository extends JpaRepository<Usuario, Integer> {
	Usuario findByUsername(String username);

	boolean existsByEmail(String email);
}