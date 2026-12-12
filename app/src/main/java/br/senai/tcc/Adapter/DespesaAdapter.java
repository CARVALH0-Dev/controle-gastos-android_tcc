package br.senai.tcc.Adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

import br.senai.tcc.Modelo.Despesa;
import br.senai.tcc.R;

public class DespesaAdapter extends RecyclerView.Adapter<DespesaAdapter.DespesaHolder> {
    private final List<Despesa> lista = new ArrayList<>();

    public DespesaAdapter(List<Despesa> inicial) {
        lista.addAll(inicial);
    }

    static class DespesaHolder extends RecyclerView.ViewHolder {
        private final TextView txId, txDescricao, txValor, txData;
        DespesaHolder(View view){
            super(view);
            txId = view.findViewById(R.id.txId);
            txDescricao = view.findViewById(R.id.txDescricao);
            txValor = view.findViewById(R.id.txValor);
            txData = view.findViewById(R.id.txData);
        }
    }

    @Override
    public DespesaHolder onCreateViewHolder(ViewGroup pai, int tipo) {
        View v = LayoutInflater.from(pai.getContext()).inflate(R.layout.item_despesa, pai, false);
        return new DespesaHolder(v);
    }

    @Override
    public void onBindViewHolder(DespesaHolder h, int position) {
        Despesa d = lista.get(position);
        h.txId.setText(String.valueOf(d.getId()));
        h.txDescricao.setText(d.getDescricao());
        h.txValor.setText(String.valueOf(d.getValor()));
        h.txData.setText(d.getData());

        h.itemView.setOnClickListener(v -> Toque.aoTocar(d));
        h.itemView.setOnLongClickListener(v -> {
            Toque.aoTocar(d);
            return true;
        });
    }

    @Override
    public int getItemCount() {
        return lista.size();
    };

    public void atualizar(List<Despesa> novos) {
        lista.clear();
        lista.addAll(novos);
        notifyDataSetChanged();
    };

    public interface ToqueDespesa{
        void aoTocar(Despesa d);
    }

    private ToqueDespesa Toque;
    public void setToque(ToqueDespesa Toque){
        this.Toque = Toque;
    }

}
