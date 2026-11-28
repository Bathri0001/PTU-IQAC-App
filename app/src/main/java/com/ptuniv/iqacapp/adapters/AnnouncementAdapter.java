package com.ptuniv.iqacapp.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.ptuniv.iqacapp.R;
import com.ptuniv.iqacapp.models.Announcement;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class AnnouncementAdapter extends RecyclerView.Adapter<AnnouncementAdapter.AnnouncementViewHolder> {

    private List<Announcement> announcements = new ArrayList<>();

    public void setAnnouncements(List<Announcement> announcements) {
        this.announcements = announcements;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public AnnouncementViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_announcement, parent, false);
        return new AnnouncementViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull AnnouncementViewHolder holder, int position) {
        Announcement announcement = announcements.get(position);
        holder.tvTitle.setText(announcement.getTitle());
        holder.tvContent.setText(announcement.getContent());
        holder.tvType.setText(announcement.getType());
        
        SimpleDateFormat sdf = new SimpleDateFormat("dd MMM yyyy", Locale.getDefault());
        holder.tvDate.setText(sdf.format(announcement.getDate()));

        // Show NEW tag if within 24 hours
        long currentTime = System.currentTimeMillis();
        long diff = currentTime - announcement.getDate();
        if (diff > 0 && diff < 24 * 60 * 60 * 1000) {
            holder.tvNewTag.setVisibility(View.VISIBLE);
        } else {
            holder.tvNewTag.setVisibility(View.GONE);
        }
    }

    @Override
    public int getItemCount() {
        return announcements.size();
    }

    static class AnnouncementViewHolder extends RecyclerView.ViewHolder {
        TextView tvTitle, tvContent, tvDate, tvType, tvNewTag;

        public AnnouncementViewHolder(@NonNull View itemView) {
            super(itemView);
            tvTitle = itemView.findViewById(R.id.tv_announcement_title);
            tvContent = itemView.findViewById(R.id.tv_announcement_content);
            tvDate = itemView.findViewById(R.id.tv_announcement_date);
            tvType = itemView.findViewById(R.id.tv_announcement_type);
            tvNewTag = itemView.findViewById(R.id.tv_new_tag);
        }
    }
}
