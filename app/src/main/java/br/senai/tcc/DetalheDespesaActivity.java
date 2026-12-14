package br.senai.tcc;

import static android.app.ProgressDialog.show;

import android.app.AlertDialog;
import android.database.sqlite.SQLiteException;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

import java.sql.SQLException;

import br.senai.tcc.Modelo.Despesa;
import br.senai.tcc.SQliteDb.DAO;
import br.senai.tcc.ValidadorDados.DadosInvalidosExeception;
import br.senai.tcc.ValidadorDados.DespesaValidador;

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
        if (d == null) {
            Toast.makeText(this, "Despesa não encontrada", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        edtDetalDescricao.setText(d.getDescricao());
        edtDetalValor.setText(String.valueOf(d.getValor()));
        edtDetalData.setText(d.getData());

        btDetalSalvar.setOnClickListener(v -> {
            String Des = edtDetalDescricao.getText().toString();
            String Val = edtDetalValor.getText().toString();
            String Dat = edtDetalData.getText().toString();

            try{
                DespesaValidador.validar(Des, Val);
                d.setDescricao(Des);
                d.setValor(Double.parseDouble(Val));
                d.setData(Dat);
                int linha = dao.atualizar(d);
                String msg = linha == 1 ? "Despesa atualizada" : "Despesa não encontrada";
                Toast.makeText(this, msg, Toast.LENGTH_SHORT).show();
                finish();
            }catch(DadosInvalidosExeception e){
                Toast.makeText(this, e.getMessage(), Toast.LENGTH_LONG).show();
            }catch(SQLiteException e){
                Log.e("DB",  "Falaha ao atualizar", e);
                Toast.makeText(this, "Não foi possível salvar", Toast.LENGTH_LONG).show();
            }

        });

        btDetalDeletar.setOnClickListener(v -> {
            new AlertDialog.Builder(this)
                    .setTitle("Deletar Despesa")
                    .setMessage("Excluir " + d.getDescricao() + "?")
                    .setPositiveButton("Excluir", (dialog, which) -> {
                        try {
                            dao.Excluir(d.getId());
                            finish();
                        } catch (SQLiteException e) {
                            Log.e("DB", "Falha ao excluir", e);
                            Toast.makeText(this, "Não foi possível excluir", Toast.LENGTH_LONG).show();
                        }
                    })
                    .setNegativeButton("Cancelar", null)
                    .show();
        });
    }
}