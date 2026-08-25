package com.skoolage.vascodasilva;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class BancoHelper extends SQLiteOpenHelper {

    private static final String NOME_BANCO = "historico_cripto.db";
    private static final int VERSAO_BANCO = 1;

    public static final String TABELA = "consultas";

    public static final String COL_ID = "id";
    public static final String COL_MOEDA = "moeda";
    public static final String COL_PRECO_USD = "preco_usd";
    public static final String COL_PRECO_BRL = "preco_brl";
    public static final String COL_DATA_HORA = "data_hora";
    public static final String COL_TEMPO_REDE = "tempo_rede_ms";
    public static final String COL_TEMPO_BANCO = "tempo_banco_ms";

    public BancoHelper(Context context) {
        super(context, NOME_BANCO, null, VERSAO_BANCO);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {

        String sql = "CREATE TABLE " + TABELA + " (" +
                COL_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COL_MOEDA + " TEXT NOT NULL, " +
                COL_PRECO_USD + " REAL NOT NULL, " +
                COL_PRECO_BRL + " REAL NOT NULL, " +
                COL_DATA_HORA + " TEXT NOT NULL, " +
                COL_TEMPO_REDE + " INTEGER NOT NULL, " +
                COL_TEMPO_BANCO + " INTEGER NOT NULL" +
                ")";

        db.execSQL(sql);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int versaoAntiga, int versaoNova) {
        db.execSQL("DROP TABLE IF EXISTS " + TABELA);
        onCreate(db);
    }
}