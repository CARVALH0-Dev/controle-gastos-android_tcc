package br.senai.tcc.SQliteDb;

import android.content.ContentValues;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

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
        db.insert("Despesa", null, v);
        db.close();
    }
}
