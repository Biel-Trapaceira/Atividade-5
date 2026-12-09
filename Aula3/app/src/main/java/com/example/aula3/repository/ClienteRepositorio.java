package com.example.aula3.repository;

import com.example.aula3.models.Cliente;

import java.util.ArrayList;
import java.util.List;

public class ClienteRepositorio {
    private final List<Cliente> lista = new ArrayList<>();
    private int proximoId = 1;

    public void adicionar(String nome, String telefone){
        lista.add(new Cliente(proximoId++, nome, telefone));
    }

    public List<Cliente> listar(){
        return new ArrayList<>(lista);
    }
}
