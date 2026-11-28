package com.ptuniv.iqacapp.fragments;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.ptuniv.iqacapp.databinding.FragmentPortalLinksBinding;

public class PortalLinksFragment extends Fragment {

    private FragmentPortalLinksBinding binding;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentPortalLinksBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        // University Portals
        binding.btnLinkAdmin.setOnClickListener(v -> openUrl("https://sites.google.com/ptuniv.edu.in/vcoffice/home"));
        binding.btnLinkCoe.setOnClickListener(v -> openUrl("https://sites.google.com/view/ptu-coe/home"));
        binding.btnLinkFee.setOnClickListener(v -> openUrl("https://payments.billdesk.com/bdcollect/pay?p1=762&p2=15"));
        binding.btnLinkHostel.setOnClickListener(v -> openUrl("https://payments.billdesk.com/bdcollect/bd/puducherrytechuniv/7792"));
        binding.btnLinkExamFee.setOnClickListener(v -> openUrl("https://payments.billdesk.com/bdcollect/bd/ptu/10512"));
        binding.btnLinkIeee.setOnClickListener(v -> openUrl("https://ptuniv.edu.in/ieee-sb/"));
        binding.btnLinkIis.setOnClickListener(v -> openUrl("https://www.pytuiis.org/"));
        binding.btnLinkTnp.setOnClickListener(v -> openUrl("https://ptuniv.edu.in/tnp/"));
        binding.btnLinkAlumni.setOnClickListener(v -> openUrl("https://ptuaa.ptuniv.edu.in/"));
        binding.btnLinkVlab.setOnClickListener(v -> openUrl("https://ptuniv.edu.in/ece-vlab/login.html"));
        binding.btnLinkContact.setOnClickListener(v -> openUrl("https://ptuniv.edu.in/#main-footer"));

        // Department Links
        binding.btnDeptCe.setOnClickListener(v -> openUrl("https://ptuniv.edu.in/ce"));
        binding.btnDeptChe.setOnClickListener(v -> openUrl("https://ptuniv.edu.in/che"));
        binding.btnDeptCse.setOnClickListener(v -> openUrl("https://ptuniv.edu.in/cse"));
        binding.btnDeptEce.setOnClickListener(v -> openUrl("https://ptuniv.edu.in/ece"));
        binding.btnDeptEee.setOnClickListener(v -> openUrl("https://ptuniv.edu.in/eee"));
        binding.btnDeptEie.setOnClickListener(v -> openUrl("https://ptuniv.edu.in/eie"));
        binding.btnDeptIt.setOnClickListener(v -> openUrl("https://ptuniv.edu.in/it"));
        binding.btnDeptMe.setOnClickListener(v -> openUrl("https://ptuniv.edu.in/me"));
    }

    private void openUrl(String url) {
        Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(url));
        startActivity(intent);
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
