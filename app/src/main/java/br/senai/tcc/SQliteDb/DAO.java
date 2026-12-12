package br.senai.tcc.SQliteDb;

public class DAO {
    private DbHelper helper;

    public DAO(Context context) {
        helper = new DbHelper(context);
    }

}
