package com.ptuniv.iqacapp.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.ptuniv.iqacapp.adapters.CommitteeAdapter;
import com.ptuniv.iqacapp.databinding.FragmentCommitteesBinding;
import com.ptuniv.iqacapp.models.Committee;
import com.ptuniv.iqacapp.viewmodels.IQACViewModel;

public class CommitteesFragment extends Fragment {

    private FragmentCommitteesBinding binding;
    private IQACViewModel viewModel;
    private CommitteeAdapter adapter;
    private String selectedDept = "CSE";

    private final String[] departments = {"CSE", "ECE", "IT", "EIE", "MTE", "EEE", "CIVIL", "MECHANICAL", "MATHS", "CHEMISTRY", "PHYSICS", "AI&DS"};

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentCommitteesBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        viewModel = new ViewModelProvider(requireActivity()).get(IQACViewModel.class);

        setupSpinner();
        setupRecyclerView();
        observeCommittees();
        setupAddButton();
    }

    private void setupSpinner() {
        ArrayAdapter<String> spinnerAdapter = new ArrayAdapter<>(requireContext(), android.R.layout.simple_dropdown_item_1line, departments);
        binding.spinnerDepartments.setAdapter(spinnerAdapter);
        binding.spinnerDepartments.setText(departments[0], false);
        
        binding.spinnerDepartments.setOnItemClickListener((parent, view, position, id) -> {
            selectedDept = departments[position];
            observeCommittees();
        });
    }

    private void setupRecyclerView() {
        adapter = new CommitteeAdapter();
        binding.rvCommittees.setLayoutManager(new LinearLayoutManager(getContext()));
        binding.rvCommittees.setAdapter(adapter);
    }

    private void observeCommittees() {
        viewModel.getCommitteesByDept(selectedDept).observe(getViewLifecycleOwner(), committees -> {
            adapter.setCommittees(committees);
            binding.tvNoData.setVisibility(committees.isEmpty() ? View.VISIBLE : View.GONE);
        });

        viewModel.getCurrentUser().observe(getViewLifecycleOwner(), user -> updateFabVisibility());
        viewModel.getGeoFenceStatus().observe(getViewLifecycleOwner(), status -> updateFabVisibility());
    }

    private void updateFabVisibility() {
        binding.fabAddCommittee.setVisibility(viewModel.canPerformSensitiveAction() ? View.VISIBLE : View.GONE);
    }

    private void setupAddButton() {
        binding.fabAddCommittee.setOnClickListener(v -> {
            // Demo: Add a dynamic committee record
            Committee committee = new Committee(
                selectedDept,
                "2023-24",
                "Dr. Admin (Chair), Dr. Faculty (Co-chair)",
                "Quality Monitoring",
                "path/to/doc"
            );
            viewModel.addCommittee(committee);
            Toast.makeText(getContext(), "Committee record added for " + selectedDept, Toast.LENGTH_SHORT).show();
        });
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
