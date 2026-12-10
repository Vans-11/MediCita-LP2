package com.medifarma.medicita.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.medifarma.medicita.model.usuario.Usuario;
import com.medifarma.medicita.repository.usuario.IUsuarioRepository;

@Service
public class LoginService {

	@Autowired
	private IUsuarioRepository repoUsua;

	public Usuario validarUsuario(String username, String password) {
		Usuario u = repoUsua.findByUsername(username);

		if (u != null && u.getPassword().equals(password)) {
			return u;
		}

		return null;
	}
}
