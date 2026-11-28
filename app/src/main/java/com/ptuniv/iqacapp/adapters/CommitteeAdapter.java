package com.ptuniv.iqacapp.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.ptuniv.iqacapp.R;
import com.ptuniv.iqacapp.models.Committee;
import java.util.ArrayList;
import java.util.List;

public class CommitteeAdapter extends RecyclerView.Adapter<CommitteeAdapter.CommitteeViewHolder> {

    private List<Committee> committees = new ArrayList<>();

    public void setCommittees(List<Committee> committees) {
        this.committees = committees;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public CommitteeViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_committee, parent, false);
        return new CommitteeViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull CommitteeViewHolder holder, int position) {
        Committee committee = committees.get(position);
        holder.tvYear.setText(committee.getYear());
        holder.tvMembers.setText(committee.getMembers());
        holder.tvRoles.setText(committee.getRoles());
    }

    @Override
    public int getItemCount() {
        return committees.size();
    }

    static class CommitteeViewHolder extends RecyclerView.ViewHolder {
        TextView tvYear, tvMembers, tvRoles;

        public CommitteeViewHolder(@NonNull View itemView) {
            super(itemView);
            tvYear = itemView.findViewById(R.id.tv_committee_year);
            tvMembers = itemView.findViewById(R.id.tv_committee_members);
            tvRoles = itemView.findViewById(R.id.tv_committee_roles);
        }
    }
}
