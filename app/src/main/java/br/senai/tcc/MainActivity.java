package br.senai.tcc;

import android.app.AlertDialog;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

import br.senai.tcc.Adapter.DespesaAdapter;
import br.senai.tcc.Modelo.Despesa;
import br.senai.tcc.SQliteDb.DAO;

public class MainActivity extends AppCompatActivity {

    private DespesaAdapter adapter;
    private DAO dao;

    private Button btnNova;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_listadespesa);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.rvLista_Despesa), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        dao = new DAO(this);

        RecyclerView rv = findViewById(R.id.rvLista_Despesa);
        rv.setLayoutManager(new LinearLayoutManager(this));
        adapter = new DespesaAdapter(dao.listar());
        rv.setAdapter(adapter);


        adapter.setToque(new DespesaAdapter.ToqueDespesa() {
            @Override
            public void aoTocar(Despesa d) {
                Intent i = new Intent(MainActivity.this, DetalheDespesaActivity.class);
                i.putExtra("id", d.getId());
                startActivity(i);
            }

        });


        btnNova = findViewById(R.id.btnNova);
        btnNova.setOnClickListener( v -> {
            Intent i = new Intent(this, form_despesa.class);
            startActivity(i);
        });


    }

    @Override
    protected void onResume(){
        super.onResume();
        adapter.atualizar(dao.listar());
    };
}