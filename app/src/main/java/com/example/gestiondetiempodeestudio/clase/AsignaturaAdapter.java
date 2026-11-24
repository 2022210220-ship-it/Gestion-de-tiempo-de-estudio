package com.example.gestiondetiempodeestudio.clase;

import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.gestiondetiempodeestudio.Detalles_asignatura;
import com.example.gestiondetiempodeestudio.R;
import com.example.gestiondetiempodeestudio.model.AsignaturaProyecto;

import java.util.ArrayList;

public class AsignaturaAdapter extends RecyclerView.Adapter<AsignaturaAdapter.ViewHolder> {

    private ArrayList<AsignaturaProyecto> listaAsignaturas;

    public interface AsigEliminarClickListener {
        void AsigEliminarClick(AsignaturaProyecto asignatura);
    }

    public interface AsigEditarClickListener {
        void AsigEditarClick(AsignaturaProyecto asignatura);
    }

    private AsigEliminarClickListener listenerEliminar;

    private AsigEditarClickListener listenerEditar;

    public AsignaturaAdapter(ArrayList<AsignaturaProyecto> listaAsignaturas, AsigEliminarClickListener listenerEliminar, AsigEditarClickListener listenerEditar) {
        this.listaAsignaturas = listaAsignaturas;
        this.listenerEliminar = listenerEliminar;
        this.listenerEditar = listenerEditar;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View vista = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_asignatura, parent, false);

        return new ViewHolder(vista);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {

        AsignaturaProyecto asignatura = listaAsignaturas.get(position);
        holder.txtNombreAsignatura.setText(asignatura.getNombre());
        holder.btnEliminarAsignatura.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (listenerEliminar != null) {
                    listenerEliminar.AsigEliminarClick(asignatura);
                }

            }
        });

        holder.btnEditarAsignatura.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (listenerEditar != null) {
                    listenerEditar.AsigEditarClick(asignatura);
                }
            }
        });

        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(v.getContext(), Detalles_asignatura.class);
                intent.putExtra("idAsignatura", asignatura.getIdAsignatura());
                intent.putExtra("idUsuario", asignatura.getIdUsuario());
                intent.putExtra("nombre", asignatura.getNombre());
                intent.putExtra("descripcion", asignatura.getDescripcion());
                intent.putExtra("tipo", asignatura.getTipo());
                intent.putExtra("fechaCreacion", asignatura.getFechaCreacion());
                v.getContext().startActivity(intent);

            }
        });

    }

    @Override
    public int getItemCount() {

        return listaAsignaturas.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {

        TextView txtNombreAsignatura;

        Button btnEliminarAsignatura,btnEditarAsignatura;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            txtNombreAsignatura = itemView.findViewById(R.id.txtNombreAsignatura);
            btnEditarAsignatura=itemView.findViewById(R.id.btnEditarAsignatura);
            btnEliminarAsignatura=itemView.findViewById(R.id.btnEliminarAsignatura);


        }
    }
}