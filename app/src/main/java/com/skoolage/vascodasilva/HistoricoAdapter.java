package com.skoolage.vascodasilva;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class HistoricoAdapter extends RecyclerView.Adapter<HistoricoAdapter.ViewHolder> {

    private final List<ConsultaModel> lista;

    public HistoricoAdapter(List<ConsultaModel> lista){
        this.lista = lista;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType){
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_historico, parent, false);

        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position){
        ConsultaModel item = lista.get(position);

        holder.textMoedaHora.setText(
                item.moeda.toUpperCase() + " - " + item.dataHora
        );

        holder.textPreco.setText(
                String.format("USD: $ %.2f | BRL: R$ %.2f",
                        item.precoUsd, item.precoBrl)
        );

        holder.textTempoGasto.setText(
                String.format("Rede: %d ms | Banco: %d ms",
                        item.tempoRede, item.tempoBanco)
        );
    }

    @Override
    public int getItemCount(){
        return lista.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {

        TextView textMoedaHora;
        TextView textPreco;
        TextView textTempoGasto;

        ViewHolder(View itemView){
            super(itemView);

            textMoedaHora = itemView.findViewById(R.id.txtMoedaHora);
            textPreco = itemView.findViewById(R.id.txtPreco);
            textTempoGasto = itemView.findViewById(R.id.txtTempoGasto);
        }
    }
}