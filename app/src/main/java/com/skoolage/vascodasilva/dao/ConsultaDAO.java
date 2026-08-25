package com.skoolage.vascodasilva.dao;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import com.skoolage.vascodasilva.BancoHelper;
import com.skoolage.vascodasilva.ConsultaModel;

import java.util.ArrayList;
import java.util.List;

public class ConsultaDAO {

    private BancoHelper bancoHelper;

    public ConsultaDAO(Context context) {
        bancoHelper = new BancoHelper(context);
    }

    public long inserir(ConsultaModel consulta) {
        SQLiteDatabase db = bancoHelper.getWritableDatabase();

        ContentValues valores = new ContentValues();

        valores.put(BancoHelper.COL_MOEDA, consulta.getMoeda());
        valores.put(BancoHelper.COL_PRECO_USD, consulta.getPrecoUsd());
        valores.put(BancoHelper.COL_PRECO_BRL, consulta.getPrecoBrl());
        valores.put(BancoHelper.COL_DATA_HORA, consulta.getDataHora());
        valores.put(BancoHelper.COL_TEMPO_REDE, consulta.getTempoRedeMs());
        valores.put(BancoHelper.COL_TEMPO_BANCO, consulta.getTempoBancoMs());

        return db.insert(
                BancoHelper.TABELA,
                null,
                valores
        );
    }

    public List<ConsultaModel> listarTodos() {
        List<ConsultaModel> lista = new ArrayList<>();

        SQLiteDatabase db = bancoHelper.getReadableDatabase();

        Cursor sql = db.query(
                BancoHelper.TABELA,
                null,
                null,
                null,
                null,
                null,
                BancoHelper.COL_ID + " DESC"
        );

        while (sql.moveToNext()) {

            lista.add(new ConsultaModel(
                    sql.getInt(sql.getColumnIndexOrThrow(BancoHelper.COL_ID)),
                    sql.getString(sql.getColumnIndexOrThrow(BancoHelper.COL_MOEDA)),
                    sql.getDouble(sql.getColumnIndexOrThrow(BancoHelper.COL_PRECO_USD)),
                    sql.getDouble(sql.getColumnIndexOrThrow(BancoHelper.COL_PRECO_BRL)),
                    sql.getString(sql.getColumnIndexOrThrow(BancoHelper.COL_DATA_HORA)),
                    sql.getLong(sql.getColumnIndexOrThrow(BancoHelper.COL_TEMPO_REDE)),
                    sql.getLong(sql.getColumnIndexOrThrow(BancoHelper.COL_TEMPO_BANCO))
            ));
        }

        sql.close();

        return lista;
    }
}