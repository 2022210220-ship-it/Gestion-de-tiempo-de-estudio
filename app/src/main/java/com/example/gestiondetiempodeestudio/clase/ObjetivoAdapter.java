package com.example.gestiondetiempodeestudio.clase;

import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.gestiondetiempodeestudio.Detalles_objetivos;
import com.example.gestiondetiempodeestudio.R;
import com.example.gestiondetiempodeestudio.model.Objetivo;

import java.util.ArrayList;

public class ObjetivoAdapter extends RecyclerView.Adapter<ObjetivoAdapter.ViewHolder>{

    private ArrayList<Objetivo> listaObejtivos;

    public ObjetivoAdapter(ArrayList<Objetivo> listaObejtivos) {
        this.listaObejtivos = listaObejtivos;
    }

    @NonNull
    @Override
    public ObjetivoAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View vista = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_objetivos, parent, false);
        return new ViewHolder(vista);

    }

    @Override
    public void onBindViewHolder(@NonNull ObjetivoAdapter.ViewHolder holder, int position) {
        Objetivo objetivo = listaObejtivos.get(position);
        holder.txtNombreObjetivos.setText(objetivo.getNombre());
        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i =new Intent(v.getContext(), Detalles_objetivos.class);
                i.putExtra("idObjetivo", objetivo.getIdObjetivo());
                i.putExtra("idAsignatura", objetivo.getIdAsignatura());
                i.putExtra("nombre",objetivo.getNombre());
                i.putExtra("descripcion",objetivo.getDescripcion());
                v.getContext().startActivity(i);

            }
        });

    }

    @Override
    public int getItemCount() {
        return listaObejtivos.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        TextView txtNombreObjetivos;
        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            txtNombreObjetivos=itemView.findViewById(R.id.txtNombreObjetivos);

        }
    }
}
