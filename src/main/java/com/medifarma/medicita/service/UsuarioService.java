package com.medifarma.medicita.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.medifarma.medicita.model.usuario.Usuario;
import com.medifarma.medicita.repository.usuario.IUsuarioRepository;

@Service
public class UsuarioService {

	@Autowired
	private IUsuarioRepository repository;

	public Usuario registrarUsuario(Usuario usuario) {

		usuario.setEmail(usuario.getEmail().trim().toLowerCase());
		usuario.setUsername(usuario.getUsername().trim().toLowerCase());

		if (repository.existsByEmail(usuario.getEmail())) {
			throw new RuntimeException("Este correo ya está en uso.");
		}

		return repository.save(usuario);
	}
}