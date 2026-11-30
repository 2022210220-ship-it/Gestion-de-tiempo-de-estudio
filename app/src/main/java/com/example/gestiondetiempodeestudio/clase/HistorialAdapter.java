
package com.example.gestiondetiempodeestudio.clase;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Button;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.gestiondetiempodeestudio.model.Historial;
import com.example.gestiondetiempodeestudio.R;

import java.util.ArrayList;

public class HistorialAdapter extends RecyclerView.Adapter<HistorialAdapter.ViewHolder> {
    private ArrayList<Historial> listaHistorial;
    public interface OnEliminarClickListener {
        void onEliminarClick(Historial historial);
    }
    private OnEliminarClickListener listener;

    public HistorialAdapter(
            ArrayList<Historial> listaHistorial,
            OnEliminarClickListener listener) {

        this.listaHistorial = listaHistorial;
        this.listener = listener;
    }

    @NonNull
    @Override
    public HistorialAdapter.ViewHolder onCreateViewHolder(
            @NonNull ViewGroup parent, int viewType) {

        View vista = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_historial, parent, false);

        return new ViewHolder(vista);
    }

    @Override
    public void onBindViewHolder(
            @NonNull HistorialAdapter.ViewHolder holder, int position) {
        Historial historial = listaHistorial.get(position);
        holder.txtNombreAsignaturaH.setText(historial.getNombreAsignatura());
        holder.txtNombreTareaH.setText(historial.getNombreTarea());
        holder.txtFechaSesionH.setText("Inicio: " + historial.getFechaInicio());
        holder.txtFechaFinH.setText("Finalización: " + historial.getFechaFin());
        holder.txtConfiguracionPomodoroH.setText("Configuración: " + historial.getNombreConfiguracion());
        holder.txtTiempoTotalH.setText("Tiempo transcurrido: " + historial.getTiempoTotal() + " minutos");
        holder.txtEstadoH.setText(historial.getEstado());

       holder.btnEliminarHistorial.setOnClickListener(new View.OnClickListener() {
           @Override
           public void onClick(View v) {
               if (listener != null) {
                   listener.onEliminarClick(historial);
               }

           }
       });
    }

    @Override
    public int getItemCount() {
        return listaHistorial.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        TextView txtNombreAsignaturaH,txtNombreTareaH,txtFechaSesionH,txtFechaFinH,txtConfiguracionPomodoroH, txtTiempoTotalH,txtEstadoH;
        Button btnEliminarHistorial;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            txtNombreAsignaturaH = itemView.findViewById(R.id.txtNombreAsignaturaH);
            txtNombreTareaH = itemView.findViewById(R.id.txtNombreTareaH);
            txtFechaSesionH = itemView.findViewById(R.id.txtFechaSesionH);
            txtFechaFinH = itemView.findViewById(R.id.txtFechaFinH);
            txtConfiguracionPomodoroH = itemView.findViewById(R.id.txtConfiguracionPomodoroH);
            txtTiempoTotalH = itemView.findViewById(R.id.txtTiempoTotalH);
            txtEstadoH = itemView.findViewById(R.id.txtEstadoH);
            btnEliminarHistorial = itemView.findViewById(R.id.btnEliminarHistorial);
        }
    }
}
