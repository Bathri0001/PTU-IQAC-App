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
import com.google.android.material.tabs.TabLayout;
import com.ptuniv.iqacapp.adapters.DocumentAdapter;
import com.ptuniv.iqacapp.databinding.FragmentDocumentsBinding;
import com.ptuniv.iqacapp.models.Document;
import com.ptuniv.iqacapp.viewmodels.IQACViewModel;

public class DocumentsFragment extends Fragment {

    private FragmentDocumentsBinding binding;
    private IQACViewModel viewModel;
    private DocumentAdapter adapter;
    private String currentType = "audit";

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentDocumentsBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        viewModel = new ViewModelProvider(requireActivity()).get(IQACViewModel.class);

        setupRecyclerView();
        setupTabs();
        observeDocuments();
        setupUploadButton();
    }

    private void setupRecyclerView() {
        adapter = new DocumentAdapter();
        binding.rvDocuments.setLayoutManager(new LinearLayoutManager(getContext()));
        binding.rvDocuments.setAdapter(adapter);

        adapter.setOnDocumentClickListener(new DocumentAdapter.OnDocumentClickListener() {
            @Override
            public void onDownloadClick(Document document) {
                Toast.makeText(getContext(), "Downloading: " + document.getTitle(), Toast.LENGTH_SHORT).show();
            }

            @Override
            public void onDeleteClick(Document document) {
                if (viewModel.canPerformSensitiveAction()) {
                    viewModel.deleteDocument(document);
                } else {
                    Toast.makeText(getContext(), "Access Denied (Admin Only + Campus only)", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }

    private void setupTabs() {
        binding.tabLayout.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() {
            @Override
            public void onTabSelected(TabLayout.Tab tab) {
                switch (tab.getPosition()) {
                    case 0: currentType = "audit"; break;
                    case 1: currentType = "atr"; break;
                    case 2: currentType = "meeting"; break;
                    case 3: currentType = "policy"; break;
                }
                observeDocuments();
            }

            @Override
            public void onTabUnselected(TabLayout.Tab tab) {}

            @Override
            public void onTabReselected(TabLayout.Tab tab) {}
        });
    }

    private void observeDocuments() {
        viewModel.getDocuments(currentType).observe(getViewLifecycleOwner(), documents -> {
            adapter.setDocuments(documents);
            binding.tvNoData.setVisibility(documents.isEmpty() ? View.VISIBLE : View.GONE);
        });

        viewModel.getCurrentUser().observe(getViewLifecycleOwner(), user -> updateFabVisibility());
        viewModel.getGeoFenceStatus().observe(getViewLifecycleOwner(), status -> updateFabVisibility());
    }

    private void updateFabVisibility() {
        binding.fabAdd.setVisibility(viewModel.canPerformSensitiveAction() ? View.VISIBLE : View.GONE);
    }

    private void setupUploadButton() {
        binding.fabAdd.setOnClickListener(v -> {
            Document newDoc = new Document(
                "New " + currentType.toUpperCase() + " Doc",
                currentType,
                "dynamic/path",
                System.currentTimeMillis(),
                "Authorized User"
            );
            viewModel.addDocument(newDoc);
            Toast.makeText(getContext(), "Document uploaded successfully", Toast.LENGTH_SHORT).show();
        });
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
