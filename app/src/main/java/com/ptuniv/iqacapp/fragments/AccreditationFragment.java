package com.ptuniv.iqacapp.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.ptuniv.iqacapp.adapters.DocumentAdapter;
import com.ptuniv.iqacapp.databinding.FragmentAccreditationBinding;
import com.ptuniv.iqacapp.models.Document;
import com.ptuniv.iqacapp.viewmodels.IQACViewModel;
import java.util.Calendar;

public class AccreditationFragment extends Fragment {

    private FragmentAccreditationBinding binding;
    private IQACViewModel viewModel;
    private DocumentAdapter adapter;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentAccreditationBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        viewModel = new ViewModelProvider(requireActivity()).get(IQACViewModel.class);
        
        setupRecyclerView();
        observeDocuments();
        setupUploadButton();
    }

    private void setupRecyclerView() {
        adapter = new DocumentAdapter();
        binding.rvAccreditation.setLayoutManager(new LinearLayoutManager(getContext()));
        binding.rvAccreditation.setAdapter(adapter);

        adapter.setOnDocumentClickListener(new DocumentAdapter.OnDocumentClickListener() {
            @Override
            public void onDownloadClick(Document document) {
                Toast.makeText(getContext(), "Downloading: " + document.getTitle(), Toast.LENGTH_SHORT).show();
            }

            @Override
            public void onDeleteClick(Document document) {
                if (viewModel.canPerformSensitiveAction()) {
                    viewModel.deleteDocument(document);
                    Toast.makeText(getContext(), "Deleted", Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(getContext(), "Permission denied", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }

    private void observeDocuments() {
        viewModel.getDocuments("accreditation").observe(getViewLifecycleOwner(), documents -> {
            adapter.setDocuments(documents);
            binding.tvNoData.setVisibility(documents.isEmpty() ? View.VISIBLE : View.GONE);
        });

        viewModel.getCurrentUser().observe(getViewLifecycleOwner(), user -> {
            binding.fabAdd.setVisibility(viewModel.canPerformSensitiveAction() ? View.VISIBLE : View.GONE);
        });
        
        viewModel.getGeoFenceStatus().observe(getViewLifecycleOwner(), inside -> {
            binding.fabAdd.setVisibility(viewModel.canPerformSensitiveAction() ? View.VISIBLE : View.GONE);
        });
    }

    private void setupUploadButton() {
        binding.fabAdd.setOnClickListener(v -> {
            int year = Calendar.getInstance().get(Calendar.YEAR);
            Document newDoc = new Document(
                "NAAC Report " + year,
                "accreditation",
                "path/to/file.pdf",
                System.currentTimeMillis(),
                "Admin"
            );
            viewModel.addDocument(newDoc);
            Toast.makeText(getContext(), "Document added dynamically!", Toast.LENGTH_SHORT).show();
        });
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
