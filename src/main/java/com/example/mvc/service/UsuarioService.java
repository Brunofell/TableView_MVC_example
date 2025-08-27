package com.example.mvc.service;

import com.example.mvc.domain.Usuario;
import com.example.mvc.repository.UsuarioRepository;

import java.util.List;

public class UsuarioService {
    private UsuarioRepository repository;

    public UsuarioService() {
        this.repository = new UsuarioRepository();
    }

    public List<Usuario> listarUsuarios() {
        // Aqui você poderia aplicar filtros, regras de negócio etc.
        return repository.buscarTodos();
    }
}