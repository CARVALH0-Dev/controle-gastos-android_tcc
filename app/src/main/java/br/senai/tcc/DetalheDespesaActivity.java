package br.senai.tcc;

import static android.app.ProgressDialog.show;

import android.app.AlertDialog;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

import br.senai.tcc.Modelo.Despesa;
import br.senai.tcc.SQliteDb.DAO;

public class DetalheDespesaActivity extends AppCompatActivity {

    private DAO dao;
    private EditText edtDetalDescricao;
    private EditText edtDetalValor;
    private EditText edtDetalData;
    private Button btDetalSalvar;
    private Button btDetalDeletar;

    private int id;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_detalhe_despesa);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        dao = new DAO(this);

        edtDetalDescricao = findViewById(R.id.edtDetalDescricao);
        edtDetalValor = findViewById(R.id.edtDetalValor);
        edtDetalData = findViewById(R.id.edtDetalData);
        btDetalSalvar = findViewById(R.id.btDetalSalvar);
        btDetalDeletar = findViewById(R.id.btDetalDeletar);

        id = getIntent().getIntExtra("id", -1);
        Despesa d = dao.buscarPorId(id);

        btDetalSalvar.setOnClickListener(v -> {
            String Des = edtDetalDescricao.getText().toString();
            String Val = edtDetalValor.getText().toString();
            String Dat = edtDetalData.getText().toString();

            d.setDescricao(Des);
            d.setValor(Double.parseDouble(Val));
            d.setData(Dat);
            dao.atualizar(d);

            finish();
        });

        btDetalDeletar.setOnClickListener(v -> {
            new AlertDialog.Builder(this)
                    .setTitle("Deletar Despesa")
                    .setMessage("Excluir " + d.getDescricao() + "?")
                    .setPositiveButton("Excluir", (dialog, which) -> {
                        dao.Excluir(d.getId());
                        finish();
                    })
                    .setNegativeButton("Cancelar", null)
                    .show();
        });
    }
}