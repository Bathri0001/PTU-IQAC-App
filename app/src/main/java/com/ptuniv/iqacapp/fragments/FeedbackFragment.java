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
import com.ptuniv.iqacapp.adapters.FeedbackAdapter;
import com.ptuniv.iqacapp.databinding.FragmentFeedbackBinding;
import com.ptuniv.iqacapp.models.Feedback;
import com.ptuniv.iqacapp.viewmodels.IQACViewModel;

public class FeedbackFragment extends Fragment {

    private FragmentFeedbackBinding binding;
    private IQACViewModel viewModel;
    private FeedbackAdapter adapter;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentFeedbackBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        viewModel = new ViewModelProvider(requireActivity()).get(IQACViewModel.class);

        setupAdminView();
        setupFormListeners();
        observeViewModel();
    }

    private void setupAdminView() {
        adapter = new FeedbackAdapter();
        binding.rvFeedbacks.setLayoutManager(new LinearLayoutManager(getContext()));
        binding.rvFeedbacks.setAdapter(adapter);
    }

    private void setupFormListeners() {
        binding.cardStudentFeedback.setOnClickListener(v -> submitDemoFeedback("Student"));
        binding.cardFacultyFeedback.setOnClickListener(v -> submitDemoFeedback("Faculty"));
        binding.cardAlumniFeedback.setOnClickListener(v -> submitDemoFeedback("Alumni"));
    }

    private void submitDemoFeedback(String type) {
        Feedback feedback = new Feedback(
                type,
                "Dynamic User",
                "Quality of " + type + " facilities is excellent.",
                System.currentTimeMillis()
        );
        viewModel.submitFeedback(feedback);
        Toast.makeText(getContext(), type + " Feedback Submitted", Toast.LENGTH_SHORT).show();
    }

    private void observeViewModel() {
        viewModel.getCurrentUser().observe(getViewLifecycleOwner(), user -> {
            if (viewModel.isSuperAdmin()) {
                binding.scrollForms.setVisibility(View.GONE);
                binding.rvFeedbacks.setVisibility(View.VISIBLE);
                binding.tvFeedbackSubtitle.setText("Reviewing all submissions");
                loadAllFeedbacks();
            } else {
                binding.scrollForms.setVisibility(View.VISIBLE);
                binding.rvFeedbacks.setVisibility(View.GONE);
            }
        });
    }

    private void loadAllFeedbacks() {
        viewModel.getAllFeedbacks().observe(getViewLifecycleOwner(), feedbacks -> {
            adapter.setFeedbacks(feedbacks);
        });
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
