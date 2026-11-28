package com.ptuniv.iqacapp.fragments;

import android.app.AlertDialog;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.SearchView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.google.android.material.snackbar.Snackbar;
import com.ptuniv.iqacapp.R;
import com.ptuniv.iqacapp.adapters.AnnouncementAdapter;
import com.ptuniv.iqacapp.adapters.DignitaryAdapter;
import com.ptuniv.iqacapp.databinding.FragmentHomeBinding;
import com.ptuniv.iqacapp.models.Announcement;
import com.ptuniv.iqacapp.models.Dignitary;
import com.ptuniv.iqacapp.models.User;
import com.ptuniv.iqacapp.models.UserRole;
import com.ptuniv.iqacapp.viewmodels.IQACViewModel;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class HomeFragment extends Fragment {

    private FragmentHomeBinding binding;
    private IQACViewModel viewModel;
    private AnnouncementAdapter adapter;
    private List<Announcement> allVisibleAnnouncements = new ArrayList<>();
    private int lastListSize = -1;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentHomeBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        viewModel = new ViewModelProvider(requireActivity()).get(IQACViewModel.class);

        setupSearch();
        setupAnnouncements();
        setupDignitaries();
        observeViewModel();
        setupFAB();
        
        binding.tvRollingNews.setSelected(true); // Enable Marquee
    }

    private void setupSearch() {
        binding.searchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextSubmit(String query) {
                performFilter(query);
                return true;
            }

            @Override
            public boolean onQueryTextChange(String newText) {
                performFilter(newText);
                return true;
            }
        });
    }

    private void performFilter(String query) {
        if (query.isEmpty()) {
            adapter.setAnnouncements(allVisibleAnnouncements);
        } else {
            List<Announcement> filtered = allVisibleAnnouncements.stream()
                    .filter(a -> a.getTitle().toLowerCase().contains(query.toLowerCase()) || 
                                a.getContent().toLowerCase().contains(query.toLowerCase()))
                    .collect(Collectors.toList());
            adapter.setAnnouncements(filtered);
        }
    }

    private void setupAnnouncements() {
        adapter = new AnnouncementAdapter();
        binding.rvAnnouncements.setLayoutManager(new LinearLayoutManager(getContext()));
        binding.rvAnnouncements.setAdapter(adapter);

        viewModel.getAnnouncements().observe(getViewLifecycleOwner(), announcements -> {
            User user = viewModel.getCurrentUser().getValue();
            String role = (user != null) ? user.getRole().toString() : "GUEST";
            
            // Role Based Filtering
            List<Announcement> filtered = announcements.stream()
                    .filter(a -> a.getTargetRole().equals("ALL") || a.getTargetRole().equals(role))
                    .collect(Collectors.toList());
            
            // Reflect Instantly Notification
            if (lastListSize != -1 && filtered.size() > lastListSize) {
                Announcement latest = filtered.get(0);
                Snackbar.make(binding.getRoot(), "NEW " + latest.getType().toUpperCase() + ": " + latest.getTitle(), Snackbar.LENGTH_LONG).show();
            }
            lastListSize = filtered.size();
            allVisibleAnnouncements = filtered;
            
            adapter.setAnnouncements(filtered);
            binding.tvNoAnnouncements.setVisibility(filtered.isEmpty() ? View.VISIBLE : View.GONE);
            
            // Update Rolling Bar
            if (!filtered.isEmpty()) {
                StringBuilder sb = new StringBuilder();
                for (int i = 0; i < Math.min(filtered.size(), 3); i++) {
                    sb.append(" [NEW] ").append(filtered.get(i).getTitle()).append(" | ");
                }
                binding.tvRollingNews.setText(sb.toString());
            }
        });
    }

    private void setupDignitaries() {
        List<Dignitary> list = new ArrayList<>();
        list.add(new Dignitary("Shri. K. Kailashnathan, I.A.S (Retd.)", "Hon'ble Lt. Governor", "Chancellor", getRes("chancellor")));
        list.add(new Dignitary("Shri. Mohammed Ahsan Abid, I.A.S.", "Sec (Higher/Tech Education)", "Pro-Chancellor", getRes("pro_chancellor")));
        list.add(new Dignitary("Dr.S Mohan", "Vice-Chancellor", "PTU", getRes("vc")));

        binding.vpDignitaries.setAdapter(new DignitaryAdapter(list));
        
        Handler h = new Handler(Looper.getMainLooper());
        h.postDelayed(new Runnable() {
            @Override
            public void run() {
                if (binding != null) {
                    int next = (binding.vpDignitaries.getCurrentItem() + 1) % 3;
                    binding.vpDignitaries.setCurrentItem(next, true);
                    h.postDelayed(this, 5000);
                }
            }
        }, 5000);
    }

    private int getRes(String name) {
        int id = getResources().getIdentifier(name, "drawable", requireContext().getPackageName());
        return id == 0 ? R.drawable.ptu_logo : id;
    }

    private void observeViewModel() {
        viewModel.getCurrentUser().observe(getViewLifecycleOwner(), user -> {
            binding.fabAddAnnouncement.setVisibility(viewModel.canPerformSensitiveAction() ? View.VISIBLE : View.GONE);
        });
    }

    private void setupFAB() {
        binding.fabAddAnnouncement.setOnClickListener(v -> showPostDialog());
    }

    private void showPostDialog() {
        AlertDialog.Builder b = new AlertDialog.Builder(requireContext());
        b.setTitle("Broadcast Dynamic Alert");
        LinearLayout l = new LinearLayout(requireContext());
        l.setOrientation(LinearLayout.VERTICAL);
        l.setPadding(50, 40, 50, 0);

        final EditText t = new EditText(requireContext()); t.setHint("Title"); l.addView(t);
        final EditText c = new EditText(requireContext()); c.setHint("Message"); l.addView(c);
        final Spinner type = new Spinner(requireContext());
        type.setAdapter(new ArrayAdapter<>(requireContext(), android.R.layout.simple_spinner_dropdown_item, new String[]{"Announcement", "Meeting", "Event", "Audit"}));
        l.addView(type);
        final Spinner role = new Spinner(requireContext());
        role.setAdapter(new ArrayAdapter<>(requireContext(), android.R.layout.simple_spinner_dropdown_item, new String[]{"ALL", "STUDENT", "FACULTY", "ADMIN"}));
        l.addView(role);

        b.setView(l);
        b.setPositiveButton("Post", (d, w) -> {
            Announcement a = new Announcement(t.getText().toString(), c.getText().toString(), System.currentTimeMillis(), "Admin", type.getSelectedItem().toString(), role.getSelectedItem().toString());
            viewModel.addAnnouncement(a);
        });
        b.show();
    }

    @Override
    public void onDestroyView() { super.onDestroyView(); binding = null; }
}
