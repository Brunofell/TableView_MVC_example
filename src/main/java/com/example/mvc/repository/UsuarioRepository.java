package com.example.mvc.repository;


import com.example.mvc.domain.Usuario;

import java.util.Arrays;
import java.util.List;

public class UsuarioRepository {
    public List<Usuario> buscarTodos() {
        return Arrays.asList(
                new Usuario(1, "Bruno", "bruno@email.com"),
                new Usuario(2, "Maria", "maria@email.com"),
                new Usuario(3, "João", "joao@email.com")
        );
    }
}