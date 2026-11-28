package com.ptuniv.iqacapp.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.ptuniv.iqacapp.R;
import com.ptuniv.iqacapp.models.Feedback;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class FeedbackAdapter extends RecyclerView.Adapter<FeedbackAdapter.FeedbackViewHolder> {

    private List<Feedback> feedbacks = new ArrayList<>();

    public void setFeedbacks(List<Feedback> feedbacks) {
        this.feedbacks = feedbacks;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public FeedbackViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_feedback_submission, parent, false);
        return new FeedbackViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull FeedbackViewHolder holder, int position) {
        Feedback feedback = feedbacks.get(position);
        holder.tvType.setText(feedback.getFormType());
        holder.tvName.setText("By: " + feedback.getRespondentName());
        SimpleDateFormat sdf = new SimpleDateFormat("dd MMM yyyy, HH:mm", Locale.getDefault());
        holder.tvDate.setText(sdf.format(feedback.getSubmittedAt()));
        holder.tvData.setText(feedback.getResponseData());
    }

    @Override
    public int getItemCount() {
        return feedbacks.size();
    }

    static class FeedbackViewHolder extends RecyclerView.ViewHolder {
        TextView tvType, tvName, tvDate, tvData;

        public FeedbackViewHolder(@NonNull View itemView) {
            super(itemView);
            tvType = itemView.findViewById(R.id.tv_feedback_type);
            tvName = itemView.findViewById(R.id.tv_respondent_name);
            tvDate = itemView.findViewById(R.id.tv_submission_date);
            tvData = itemView.findViewById(R.id.tv_feedback_data);
        }
    }
}
