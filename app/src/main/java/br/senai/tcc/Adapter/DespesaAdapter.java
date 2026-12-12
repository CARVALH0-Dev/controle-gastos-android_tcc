package br.senai.tcc.Adapter;

import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

import br.senai.tcc.Modelo.Despesa;

public class DespesaAdapter extends RecyclerView.Adapter<DespesaAdapter.DespesaHolder> {
    private final List<Despesa> lista = new ArrayList<>();

    public DespesaAdapter(List<Despesa> inicial) {
        lista.addAll(inicial);
    }


}
