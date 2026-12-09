package com.example.aula3;

import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.aula3.repository.ClienteRepositorio;

public class MainActivity extends AppCompatActivity {

    private EditText editNome;
    private EditText tell;
    private Button btnSalvar;
    private final ClienteRepositorio repo =
            new ClienteRepositorio();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        editNome = findViewById(R.id.editNome);
        tell = findViewById(R.id.tell);
        btnSalvar = findViewById(R.id.btnSalvar);

        btnSalvar.setOnClickListener(v ->{
           String nome = editNome.getText().toString();
           String tel = tell.getText().toString();

           repo.adicionar(nome, tel);
           Log.d("LISTA", "Total: " + repo.listar().size());
        });
    }
}