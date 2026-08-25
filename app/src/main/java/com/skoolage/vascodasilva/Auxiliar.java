package com.skoolage.vascodasilva;

import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

public class Auxiliar {

    public static class PrecoMoeda {
        public double usd;
        public double brl;
    }

    public static PrecoMoeda consultarPreco(String moeda) {
        try {
            String endereco =
                    "https://api.coingecko.com/api/v3/simple/price?ids="
                            + moeda
                            + "&vs_currencies=usd,brl";

            URL url = new URL(endereco);

            HttpURLConnection conexao =
                    (HttpURLConnection) url.openConnection();

            conexao.setConnectTimeout(10000);
            conexao.setReadTimeout(10000);
            conexao.setRequestMethod("GET");

            try (InputStream entrada = conexao.getInputStream()) {

                BufferedReader leitor = new BufferedReader(
                        new InputStreamReader(entrada)
                );

                StringBuilder resposta = new StringBuilder();

                String linha;

                while ((linha = leitor.readLine()) != null) {
                    resposta.append(linha);
                }

                JSONObject json =
                        new JSONObject(resposta.toString());

                if (!json.has(moeda)) {
                    return null;
                }

                JSONObject dados =
                        json.getJSONObject(moeda);

                PrecoMoeda preco = new PrecoMoeda();

                preco.usd = dados.getDouble("usd");
                preco.brl = dados.getDouble("brl");

                return preco;
            }

        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}