package com.example.mvc.domain;

public class Usuario {
    private int id;
    private String nome;
    private String email;

    public Usuario(int id, String nome, String email) {
        this.id = id;
        this.nome = nome;
        this.email = email;
    }

    // Getters e setters (JavaFX TableView usa os getters)
    public int getId() { return id; }
    public String getNome() { return nome; }
    public String getEmail() { return email; }
}