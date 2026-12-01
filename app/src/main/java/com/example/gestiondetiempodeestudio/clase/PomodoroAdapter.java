package com.example.gestiondetiempodeestudio.clase;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.gestiondetiempodeestudio.R;
import com.example.gestiondetiempodeestudio.model.ConfiguracionPomodoro;

import java.util.List;

public class PomodoroAdapter extends RecyclerView.Adapter<PomodoroAdapter.ViewHolder>{
    private List<ConfiguracionPomodoro> listaConfiguraciones;
    private OnItemClickListener listener;

    public interface OnItemClickListener {
        void onEditar(ConfiguracionPomodoro configuracion);
        void onEliminar(ConfiguracionPomodoro configuracion);
    }

    public PomodoroAdapter(List<ConfiguracionPomodoro> listaConfiguraciones, OnItemClickListener listener) {
        this.listaConfiguraciones = listaConfiguraciones;
        this.listener = listener;
    }

    @NonNull
    @Override
    public PomodoroAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View vista = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_configuracion_pomodoro, parent, false);

        return new ViewHolder(vista);
    }

    @Override
    public void onBindViewHolder(@NonNull PomodoroAdapter.ViewHolder holder, int position) {
        ConfiguracionPomodoro configuracion = listaConfiguraciones.get(position);

        holder.txtNombreConfiguracion.setText(configuracion.getNombreConfiguracion());
        holder.txtTiempoEstudio.setText("Estudio: " + configuracion.getTiempoEstudio() + " minutos");
        holder.txtDescansoCorto.setText("Descanso corto: " + configuracion.getDescansoCorto() + " minutos");
        holder.txtDescansoLargo.setText("Descanso largo: " + configuracion.getDescansoLargo() + " minutos");
        holder.txtIntervaloDescansoLargo.setText("Intervalo: cada " + configuracion.getIntervaloDescansoLargo() + " sesiones");

        holder.btnEditarConfiguracion.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (listener != null) {
                    listener.onEditar(configuracion);
                }

            }
        });

        holder.btnEliminarConfiguracion.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (listener != null) {
                    listener.onEliminar(configuracion);
                }

            }
        });

    }

    @Override
    public int getItemCount() {
        return listaConfiguraciones.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        TextView txtNombreConfiguracion, txtTiempoEstudio,txtDescansoCorto,txtDescansoLargo,txtIntervaloDescansoLargo;
        Button btnEditarConfiguracion,btnEliminarConfiguracion;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            txtNombreConfiguracion = itemView.findViewById(R.id.txtNombreConfiguracion);
            txtTiempoEstudio = itemView.findViewById(R.id.txtTiempoEstudio);
            txtDescansoCorto = itemView.findViewById(R.id.txtDescansoCorto);
            txtDescansoLargo = itemView.findViewById(R.id.txtDescansoLargo);
            txtIntervaloDescansoLargo = itemView.findViewById(R.id.txtIntervaloDescansoLargo);
            btnEditarConfiguracion = itemView.findViewById(R.id.btnEditarConfiguracion);
            btnEliminarConfiguracion = itemView.findViewById(R.id.btnEliminarConfiguracion);
        }
    }
}
