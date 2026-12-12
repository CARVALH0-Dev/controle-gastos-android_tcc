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

    /**
     * Cria o DAO inicializando o auxiliar de acesso ao banco de dados.
     * @param context contexto da aplicação ou Activity usado para abrir o banco
     */
    public DAO(Context context) {
        helper = new DbHelper(context);
    }

    /**
     * Insere uma nova despesa na tabela do banco de dados.
     *
     * @param descricao descrição da despesa
     * @param valor valor numérico da despesa
     * @param data data da despesa em formato texto
     */
    public void adicionar(String descricao, double valor, String data){
        ContentValues v = new ContentValues();
        v.put("descricao", descricao);
        v.put("valor", valor);
        v.put("data", data);

        SQLiteDatabase db = helper.getWritableDatabase();
        db.insert("Despesas", null, v);
        db.close();
    }

    /**
     * Lista todas as despesas cadastradas no banco de dados.
     *
     * @return lista com todas as despesas encontradas, ou lista vazia se não houver registros
     */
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

    /**
     * Busca uma despesa pelo seu identificador único.
     *
     * @param id identificador da linha na tabela Despesas
     * @return a despesa encontrada, ou null se o id não existir
     */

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


    /**
     * Atualiza os dados de uma despesa já cadastrada.
     *
     * @param d despesa contendo o id existente e os novos dados
     * @return o número de linhas alteradas (0 se o id não existir)
     */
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

    /**
     * Remove uma despesa do banco de dados pelo identificador.
     *
     * @param id identificador da linha na tabela Despesas
     * @return o número de linhas removidas (0 se o id não existir)
     */
    public int Excluir(int id){
        SQLiteDatabase db = helper.getWritableDatabase();
        int linhas = db.delete("Despesas", "id = ?", new String[]{ String.valueOf(id)});
        db.close();
        return linhas;
    }
}
