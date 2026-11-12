package com.example.gestiondetiempodeestudio.clase;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.gestiondetiempodeestudio.R;
import com.example.gestiondetiempodeestudio.model.SesionPlanificada;

import java.util.ArrayList;

public class PlanificacionAdapter extends RecyclerView.Adapter<PlanificacionAdapter.ViewHolder>{
    private ArrayList<SesionPlanificada> listaPlanificacion;

    public PlanificacionAdapter(ArrayList<SesionPlanificada> listaPlanificacion) {
        this.listaPlanificacion = listaPlanificacion;
    }

    @NonNull
    @Override
    public PlanificacionAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View vista = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_planificacion, parent, false);
        return new ViewHolder(vista);

    }

    @Override
    public void onBindViewHolder(@NonNull PlanificacionAdapter.ViewHolder holder, int position) {
        SesionPlanificada planificacion = listaPlanificacion.get(position);
        holder.txtNombreAsignatura.setText(planificacion.getNombreTarea());
        holder.txtFecha.setText(planificacion.getFechaSesion());
        holder.txtHora.setText(planificacion.getFechaSesion());
        holder.txtDuracion.setText(
                "Duración: " + planificacion.getDuracionPrevistaMinutos() + " minutos"
        );



    }

    @Override
    public int getItemCount() {
        return listaPlanificacion.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        TextView txtNombreAsignatura,txtFecha,txtHora,txtDuracion;
        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            txtNombreAsignatura=itemView.findViewById(R.id.txtNombreAsignatura);
           txtFecha=itemView.findViewById(R.id.txtFecha);
            txtHora=itemView.findViewById(R.id.txtHora);
            txtDuracion=itemView.findViewById(R.id.txtDuracion);
        }
    }
}
