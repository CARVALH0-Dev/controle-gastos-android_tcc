package br.senai.tcc.SQliteDb;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;
import java.util.List;

import br.senai.tcc.Modelo.Despesa;

/**
 * Gerencia as operações de acesso aos dados de despesas no banco SQLite.
 */
public class DAO {
    private DbHelper helper;

    public DAO(Context context) {
        helper = new DbHelper(context);
    }

    public void adicionar(String descricao, double valor, String data){
        ContentValues v = new ContentValues();
        v.put("descricao", descricao);
        v.put("valor", valor);
        v.put("data", data);

        SQLiteDatabase db = helper.getWritableDatabase();
        db.insert("Despesas", null, v);
        db.close();
    }

    public List<Despesa> listar() {
        List<Despesa> lista = new ArrayList<>();
        SQLiteDatabase db = helper.getReadableDatabase();
        Cursor c = db.rawQuery("SELECT id, descricao, valor, data FROM Despesas ", null);

        while (c.moveToNext()){
            lista.add(new Despesa(
                    c.getInt(0),
                    c.getString(1),
                    c.getDouble(2),
                    c.getString(3)
            ));
        }
        c.close();
        db.close();
        return lista;
    }

    public Despesa buscarPorId(int id){
        SQLiteDatabase db = helper.getReadableDatabase();
        Cursor c = db.rawQuery("SELECT id, descricao, valor, data FROM Despesas WHERE id = ? ",
                new String[] { String.valueOf(id) });
        Despesa achado = null;
        if (c.moveToFirst()) {
            achado = new Despesa(
                    c.getInt(0),
                    c.getString(1),
                    c.getDouble(2),
                    c.getString(3)
            );
        }
        c.close();
        db.close();
        return achado;
    }

    public int atualizar(Despesa d){
        ContentValues v = new ContentValues();
        v.put("descricao", d.getDescricao());
        v.put("valor", d.getValor());
        v.put("data", d.getData());

        SQLiteDatabase db = helper.getWritableDatabase();
        int linhas = db.update("Despesas", v, "id = ?", new String[]{String.valueOf( d.getId() )});
        db.close();
        return linhas;
    }

    public int Excluir(int id){
        SQLiteDatabase db = helper.getWritableDatabase();
        int linhas = db.delete("Despesas", "id = ?", new String[]{ String.valueOf(id)});
        db.close();
        return linhas;
    }
}
