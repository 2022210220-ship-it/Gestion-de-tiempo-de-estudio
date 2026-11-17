package com.example.gestiondetiempodeestudio.clase;

import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.gestiondetiempodeestudio.Detalles_asignatura;
import com.example.gestiondetiempodeestudio.R;
import com.example.gestiondetiempodeestudio.model.AsignaturaProyecto;

import java.util.ArrayList;

public class AsignaturaAdapter  extends RecyclerView.Adapter<AsignaturaAdapter.ViewHolder> {

    private ArrayList<AsignaturaProyecto> listaAsignaturas;

    public AsignaturaAdapter(ArrayList<AsignaturaProyecto> listaAsignaturas) {
        this.listaAsignaturas = listaAsignaturas;
    }

    @NonNull
    @Override
    public AsignaturaAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View vista = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_asignatura, parent, false);

        return new ViewHolder(vista);
    }

    @Override
    public void onBindViewHolder(@NonNull AsignaturaAdapter.ViewHolder holder, int position) {
        AsignaturaProyecto asignatura = listaAsignaturas.get(position);

        holder.itemView.setOnClickListener(v -> {

            Intent intent = new Intent(v.getContext(), Detalles_asignatura.class
            );

            intent.putExtra("idAsignatura", asignatura.getIdAsignaturaProyecto());

            intent.putExtra("nombre", asignatura.getNombre());

            intent.putExtra("descripcion", asignatura.getDescripcion());

            intent.putExtra("tipo", asignatura.getTipo());

            v.getContext().startActivity(intent);
        });

    }

    @Override
    public int getItemCount() {
        return listaAsignaturas.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        TextView txtNombreAsignatura;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            txtNombreAsignatura=itemView.findViewById(R.id.txtNombreAsignatura);
        }
    }
}
