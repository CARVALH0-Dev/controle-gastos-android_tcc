package br.senai.tcc;

import android.os.Bundle;
import android.util.Log;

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

        Despesa d = dao.buscarPorId(1);
        Log.d("DB", d == null ? "não achou" : d.getDescricao());
    }
}