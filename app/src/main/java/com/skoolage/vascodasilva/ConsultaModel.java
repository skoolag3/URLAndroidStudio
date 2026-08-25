package com.skoolage.vascodasilva;

public class ConsultaModel {
   public int id;
   public String moeda;
   public double precoUsd;
   public double precoBrl;
   public String dataHora;
   public long TempoRedeMs;
   public long tempoBancoMs;

    public ConsultaModel() {
    }

    public ConsultaModel(int id, String moeda, double precoUsd, double precoBrl, String dataHora, long tempoRedeMs, long tempoBancoMs) {
        this.id = id;
        this.moeda = moeda;
        this.precoUsd = precoUsd;
        this.precoBrl = precoBrl;
        this.dataHora = dataHora;
        this.TempoRedeMs = tempoRedeMs;
        this.tempoBancoMs = tempoBancoMs;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getMoeda() {
        return moeda;
    }

    public void setMoeda(String moeda) {
        this.moeda = moeda;
    }

    public double getPrecoUsd() {
        return precoUsd;
    }

    public void setPrecoUsd(double precoUsd) {
        this.precoUsd = precoUsd;
    }

    public double getPrecoBrl() {
        return precoBrl;
    }

    public void setPrecoBrl(double precoBrl) {
        this.precoBrl = precoBrl;
    }

    public String getDataHora() {
        return dataHora;
    }

    public void setDataHora(String dataHora) {
        this.dataHora = dataHora;
    }

    public long getTempoRedeMs() {
        return TempoRedeMs;
    }

    public void setTempoRedeMs(long tempoRedeMs) {
        TempoRedeMs = tempoRedeMs;
    }

    public long getTempoBancoMs() {
        return tempoBancoMs;
    }

    public void setTempoBancoMs(long tempoBancoMs) {
        this.tempoBancoMs = tempoBancoMs;
    }
}
