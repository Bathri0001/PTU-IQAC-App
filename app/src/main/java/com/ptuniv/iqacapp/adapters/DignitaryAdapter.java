package com.ptuniv.iqacapp.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.ptuniv.iqacapp.R;
import com.ptuniv.iqacapp.models.Dignitary;
import java.util.List;

public class DignitaryAdapter extends RecyclerView.Adapter<DignitaryAdapter.ViewHolder> {

    private final List<Dignitary> dignitaries;

    public DignitaryAdapter(List<Dignitary> dignitaries) {
        this.dignitaries = dignitaries;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_dignitary, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int viewType) {
        Dignitary dignitary = dignitaries.get(viewType);
        holder.name.setText(dignitary.getName());
        holder.title.setText(dignitary.getTitle());
        holder.role.setText(dignitary.getRole());
        holder.image.setImageResource(dignitary.getImageResId());
    }

    @Override
    public int getItemCount() {
        return dignitaries.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        ImageView image;
        TextView name, title, role;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            image = itemView.findViewById(R.id.iv_dignitary);
            name = itemView.findViewById(R.id.tv_dignitary_name);
            title = itemView.findViewById(R.id.tv_dignitary_title);
            role = itemView.findViewById(R.id.tv_dignitary_role);
        }
    }
}
