package com.example.gestiondetiempodeestudio.clase;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.gestiondetiempodeestudio.model.Historial;
import com.example.gestiondetiempodeestudio.R;

import java.util.ArrayList;

public class HistorialAdapter
        extends RecyclerView.Adapter<HistorialAdapter.ViewHolder> {
    private ArrayList<Historial> listaHistorial;

    public HistorialAdapter(ArrayList<Historial> listaHistorial) {
        this.listaHistorial = listaHistorial;
    }

    @NonNull
    @Override
    public HistorialAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View vista = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_historial, parent, false);
                  return new ViewHolder(vista);

    }

    @Override
    public void onBindViewHolder(@NonNull HistorialAdapter.ViewHolder holder, int position) {
        Historial historial = listaHistorial.get(position);
        holder.txtNombreAsignaturaH.setText(historial.getNombreAsignatura());

        holder.txtNombreTareaH.setText(historial.getNombreTarea());

        holder.txtFechaSesionH.setText(historial.getFechaSesion());

        holder.txtTiempoPrevistoH.setText(
                "Tiempo previsto: " + historial.getTiempoPrevisto() + " minutos"
        );

        holder.txtTiempoEfectivoH.setText(
                "Tiempo estudiado: " + historial.getTiempoEfectivo() + " minutos"
        );


    }

    @Override
    public int getItemCount() {
        return listaHistorial.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
       TextView txtNombreAsignaturaH,txtNombreTareaH,txtFechaSesionH,txtTiempoPrevistoH,txtTiempoEfectivoH;
        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            txtNombreAsignaturaH=itemView.findViewById(R.id.txtNombreAsignaturaH);
            txtNombreTareaH=itemView.findViewById(R.id.txtNombreTareaH);
            txtFechaSesionH=itemView.findViewById(R.id.txtFechaSesionH);
            txtTiempoPrevistoH=itemView.findViewById(R.id.txtTiempoPrevistoH);
            txtTiempoEfectivoH=itemView.findViewById(R.id.txtTiempoEfectivoH);
        }
    }
}
