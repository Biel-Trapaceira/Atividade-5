package com.example.aula3.models;

public class Cliente {
    private final int id;
    private final String nome;
    private final String Telefone;

    public Cliente(int id, String nome, String telefone) {
        this.id = id;
        this.nome = nome;
        Telefone = telefone;
    }
    public int getId() {
        return id;
    }
    public String getNome() {
        return nome;
    }
    public String getTelefone() {
        return Telefone;
    }
}
