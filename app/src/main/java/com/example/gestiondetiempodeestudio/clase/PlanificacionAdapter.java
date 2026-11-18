package com.example.gestiondetiempodeestudio.clase;

import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.gestiondetiempodeestudio.Detalles_planificacion;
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
        holder.txtDuracion.setText(
                "Duración: " + planificacion.getDuracionPrevistaMinutos() + " minutos"
        );
        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(v.getContext(), Detalles_planificacion.class);

                i.putExtra("idSesion", planificacion.getIdSesion());
                i.putExtra("idAsignaturaProyecto", planificacion.getIdAsignaturaProyecto());
                i.putExtra("nombreTarea", planificacion.getNombreTarea());
                i.putExtra("fechaSesion", planificacion.getFechaSesion());
                i.putExtra("duracionPrevistaMinutos", planificacion.getDuracionPrevistaMinutos());

                v.getContext().startActivity(i);

            }
        });
    }

    @Override
    public int getItemCount() {
        return listaPlanificacion.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        TextView txtNombreAsignatura,txtFecha,txtDuracion;
        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            txtNombreAsignatura=itemView.findViewById(R.id.txtNombreAsignatura);
           txtFecha=itemView.findViewById(R.id.txtFecha);
            txtDuracion=itemView.findViewById(R.id.txtDuracion);
        }
    }
}
