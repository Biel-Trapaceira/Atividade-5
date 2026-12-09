package com.example.aula3.repository;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import com.example.aula3.DbHelper;
import com.example.aula3.models.Cliente;

import java.util.ArrayList;
import java.util.List;

public class ClientesDAO {

    private DbHelper helper;
    public void adicionar(){
        ContentValues valores = new ContentValues();
        valores.put("nome", "Ana");
        valores.put("telefone", "759999999");

        SQLiteDatabase db = helper.getWritableDatabase();
        long id = db.insert("cliente", null, valores);
        db.close();
    }
    public List<Cliente> listar(){
        List<Cliente> lista = new ArrayList<>();
        SQLiteDatabase db = helper.getWritableDatabase();
        Cursor c = db.rawQuery("SELECT * FROM cliente", null);
        while (c.moveToNext()) {
            lista.add(new Cliente(c.getInt(0), c.getString(1), c.getString(2)));
        }
        c.close();
        db.close();
        return lista;
    }
    public Cliente buscarPorId(int id) {
        SQLiteDatabase db = helper.getReadableDatabase();
        Cursor c = db.rawQuery(
                "SELECT id, nome, telefone FROM cliente WHERE id = ?",
                new String[] {String.valueOf(id)});
        Cliente achado = null;
        if(c.moveToFirst()) {
            achado = new Cliente(c.getInt(0), c.getString(1), c.getString(2));
            }
        db.close();
        c.close();
        return achado;
    }
}
