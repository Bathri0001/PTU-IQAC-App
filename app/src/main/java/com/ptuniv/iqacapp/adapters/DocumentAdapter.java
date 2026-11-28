package com.ptuniv.iqacapp.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.ptuniv.iqacapp.R;
import com.ptuniv.iqacapp.models.Document;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class DocumentAdapter extends RecyclerView.Adapter<DocumentAdapter.DocumentViewHolder> {

    private List<Document> documents = new ArrayList<>();
    private OnDocumentClickListener listener;

    public interface OnDocumentClickListener {
        void onDownloadClick(Document document);
        void onDeleteClick(Document document);
    }

    public void setOnDocumentClickListener(OnDocumentClickListener listener) {
        this.listener = listener;
    }

    public void setDocuments(List<Document> documents) {
        this.documents = documents;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public DocumentViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_document, parent, false);
        return new DocumentViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull DocumentViewHolder holder, int position) {
        Document doc = documents.get(position);
        holder.tvTitle.setText(doc.getTitle());
        SimpleDateFormat sdf = new SimpleDateFormat("dd MMM yyyy", Locale.getDefault());
        holder.tvDate.setText(sdf.format(doc.getUploadDate()));
        
        holder.btnDownload.setOnClickListener(v -> {
            if (listener != null) listener.onDownloadClick(doc);
        });

        // Delete button visibility should be handled based on role, but we'll provide the click listener here
        holder.btnDelete.setOnClickListener(v -> {
            if (listener != null) listener.onDeleteClick(doc);
        });
    }

    @Override
    public int getItemCount() {
        return documents.size();
    }

    static class DocumentViewHolder extends RecyclerView.ViewHolder {
        TextView tvTitle, tvDate;
        View btnDownload, btnDelete;

        public DocumentViewHolder(@NonNull View itemView) {
            super(itemView);
            tvTitle = itemView.findViewById(R.id.tv_document_title);
            tvDate = itemView.findViewById(R.id.tv_document_date);
            btnDownload = itemView.findViewById(R.id.btn_download);
            btnDelete = itemView.findViewById(R.id.btn_delete);
        }
    }
}
