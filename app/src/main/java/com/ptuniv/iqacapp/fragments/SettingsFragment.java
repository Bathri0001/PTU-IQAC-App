package com.ptuniv.iqacapp.fragments;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.navigation.Navigation;
import com.google.firebase.auth.FirebaseAuth;
import com.ptuniv.iqacapp.R;
import com.ptuniv.iqacapp.databinding.FragmentSettingsBinding;
import com.ptuniv.iqacapp.viewmodels.IQACViewModel;

public class SettingsFragment extends Fragment {

    private FragmentSettingsBinding binding;
    private IQACViewModel viewModel;
    private FirebaseAuth mAuth;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentSettingsBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        viewModel = new ViewModelProvider(requireActivity()).get(IQACViewModel.class);
        mAuth = FirebaseAuth.getInstance();

        observeUser();

        binding.btnShareApp.setOnClickListener(v -> shareApp());

        binding.btnLogout.setOnClickListener(v -> {
            mAuth.signOut();
            Navigation.findNavController(view).navigate(R.id.nav_login);
        });
    }

    private void shareApp() {
        String shareMessage = "Download the PTU IQAC Portal app to access academic documents, committees, and more.\n\n" +
                "Download Link: https://play.google.com/store/apps/details?id=" + requireContext().getPackageName();
        
        Intent shareIntent = new Intent(Intent.ACTION_SEND);
        shareIntent.setType("text/plain");
        shareIntent.putExtra(Intent.EXTRA_SUBJECT, "PTU IQAC Portal");
        shareIntent.putExtra(Intent.EXTRA_TEXT, shareMessage);
        
        startActivity(Intent.createChooser(shareIntent, "Share app via"));
    }

    private void observeUser() {
        viewModel.getCurrentUser().observe(getViewLifecycleOwner(), user -> {
            if (user != null) {
                binding.tvProfileName.setText(user.getName());
                binding.tvProfileEmail.setText(user.getEmail());
                binding.tvProfileRole.setText(user.getRole().name());
            }
        });
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
