package br.senai.tcc.SQliteDb;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import androidx.annotation.Nullable;

public class DbHelper extends SQLiteOpenHelper {
    private static final String db_name = "Despesas.db";
    private static final int db_version = 1;

    private static final String TABLE = "Despesas";
    private static final String ID = "id";
    private static final String DESCRICAO = "descricao";
    private static final String VALOR = "valor";
    private static final String DATA = "data";
    public DbHelper(Context context) {
        super(context, db_name, null, db_version);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String sql = "CREATE TABLE " + TABLE +" ("
                    + ID + " INTEGER PRIMARY KEY AUTOINCREMENT, "
                    + DESCRICAO + " TEXT ,"
                    + VALOR + " REAL, "
                    + DATA + " TEXT)";
        db.execSQL(sql);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int antiga, int nova) {
        db.execSQL("DROP TABLE IF EXISTS Despesas");
        onCreate(db);
    }
}
