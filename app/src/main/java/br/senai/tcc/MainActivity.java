package br.senai.tcc;

import android.os.Bundle;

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

public class MainActivity extends AppCompatActivity {

    private DespesaAdapter adapter;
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

        RecyclerView rv = findViewById(R.id.rvLista_Despesa);
        rv.setLayoutManager(new LinearLayoutManager(this));

        List<Despesa> fake = new ArrayList<>();
        fake.add(new Despesa(1, "Mercado", 50.9, "12/12/2026"));
        fake.add(new Despesa(2, "Uber", 22.3, "12/12/2026"));

        adapter = new DespesaAdapter(fake);
        rv.setAdapter(adapter);

    }



}