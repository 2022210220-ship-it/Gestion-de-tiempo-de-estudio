package com.example.gestiondetiempodeestudio.clase;

import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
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

    private OnEliminarClickListener listener;

    public interface OnEliminarClickListener {
        void onEliminarClick(SesionPlanificada sesion);
    }

    private OnEditarClickListener listenerEditar;
    public interface OnEditarClickListener {
        void onEditarClick(SesionPlanificada sesion);
    }


    public PlanificacionAdapter(ArrayList<SesionPlanificada> listaPlanificacion, OnEliminarClickListener listener, OnEditarClickListener listenerEditar) {
        this.listaPlanificacion = listaPlanificacion;
        this.listener = listener;
        this.listenerEditar = listenerEditar;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View vista = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_planificacion, parent, false);

        return new ViewHolder(vista);
    }

    @Override
    public void onBindViewHolder(@NonNull PlanificacionAdapter.ViewHolder holder, int position) {
        SesionPlanificada planificacion = listaPlanificacion.get(position);
        holder.txtNombreAsignatura.setText("Asignatura: " + planificacion.getNombreAsignatura());
        holder.txtNombreTarea.setText("Tarea: " + planificacion.getNombreTarea());
        holder.txtFecha.setText("Fecha: " + planificacion.getFechaProgramada());
        holder.btnEliminarPlanificacion.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (listener != null) {
                    listener.onEliminarClick(planificacion);
                }
            }
        });

        holder.btnEditarPlanificacion.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (listenerEditar != null) {
                    listenerEditar.onEditarClick(planificacion);
                }

            }
        });

    }

    @Override
    public int getItemCount() {
        return listaPlanificacion.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        TextView txtNombreAsignatura, txtNombreTarea, txtFecha;
            Button btnEditarPlanificacion,btnEliminarPlanificacion;
        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            txtNombreAsignatura = itemView.findViewById(R.id.txtNombreAsignatura);
            txtNombreTarea = itemView.findViewById(R.id.txtNombreTarea);
            txtFecha = itemView.findViewById(R.id.txtFecha);
            btnEditarPlanificacion=itemView.findViewById(R.id.btnEditarPlanificacion);
            btnEliminarPlanificacion=itemView.findViewById(R.id.btnEliminarPlanificacion);
        }
    }
}
