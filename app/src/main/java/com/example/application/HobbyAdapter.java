package com.example.application;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class HobbyAdapter extends RecyclerView.Adapter<HobbyAdapter.HobbyViewHolder> {
    private Context context;
    private List<Hobby> hobbyList;

    public HobbyAdapter(Context context, List<Hobby> hobbyList) {
        this.context = context;
        this.hobbyList = hobbyList;
    }

    @NonNull
    @Override
    public HobbyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_hobby, parent, false);
        return new HobbyViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull HobbyViewHolder holder, int position) {
        Hobby hobby = hobbyList.get(position);
        holder.tvNombreHobby.setText(hobby.getNombre());
        holder.tvDificultadHobby.setText(context.getString(R.string.dificultad_label, hobby.getDificultad()));
        holder.itemView.setOnClickListener(v -> {
            Intent intent = new Intent(context, EditHobbyActivity.class);
            intent.putExtra("id", hobby.getId());
            intent.putExtra("nombre", hobby.getNombre());
            intent.putExtra("dificultad", hobby.getDificultad());
            context.startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return hobbyList.size();
    }

    public void setHobbyList(List<Hobby> hobbies) {
        this.hobbyList = hobbies;
        notifyDataSetChanged();
    }

    static class HobbyViewHolder extends RecyclerView.ViewHolder {
        TextView tvNombreHobby, tvDificultadHobby;
        public HobbyViewHolder(@NonNull View itemView) {
            super(itemView);
            tvNombreHobby = itemView.findViewById(R.id.tvNombreHobby);
            tvDificultadHobby = itemView.findViewById(R.id.tvDificultadHobby);
        }
    }
}
