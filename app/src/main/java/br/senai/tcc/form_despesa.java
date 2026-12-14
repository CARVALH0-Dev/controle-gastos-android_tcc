package br.senai.tcc;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

import br.senai.tcc.SQliteDb.DAO;
import br.senai.tcc.ValidadorDados.DadosInvalidosExeception;
import br.senai.tcc.ValidadorDados.DespesaValidador;

import android.database.sqlite.SQLiteException;
import android.util.Log;

public class form_despesa extends AppCompatActivity {

    private EditText edtDescricao;
    private EditText edtValor;
    private EditText edtData;
    private Button btSalvar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_form_despesa);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        DAO dao = new DAO(this);

        edtDescricao = findViewById(R.id.edtDetalDescricao);
        edtValor = findViewById(R.id.edtDetalValor);
        edtData = findViewById(R.id.edtDetalData);
        btSalvar = findViewById(R.id.btDetalSalvar);

        btSalvar.setOnClickListener(v -> {
            String Des = edtDescricao.getText().toString();
            String Val = edtValor.getText().toString();
            String Dat = edtData.getText().toString();

            try{
                DespesaValidador.validar(Des, Val);
                dao.adicionar(Des, Double.parseDouble(Val), Dat);
                finish();
            }catch (DadosInvalidosExeception e){
                Toast.makeText(this, e.getMessage(), Toast.LENGTH_LONG).show();
            }catch (SQLiteException e){
                Log.e("DB", "Falha ao cadastrar", e);
                Toast.makeText(this, "Não foi possível salvar", Toast.LENGTH_LONG).show();
            }

        });

    }
}