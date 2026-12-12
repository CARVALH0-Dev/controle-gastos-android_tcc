package br.senai.tcc.SQliteDb;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import androidx.annotation.Nullable;

public class DbHelper extends SQLiteOpenHelper {
    private static final String db_name = "Despesas.db";
    private static final int db_version = 1;

    public DbHelper(Context context) {
        super(context, db_name, null, db_version);
    }
}
