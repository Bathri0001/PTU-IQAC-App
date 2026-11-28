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
import androidx.navigation.Navigation;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.ptuniv.iqacapp.R;
import com.ptuniv.iqacapp.databinding.FragmentRegisterBinding;
import com.ptuniv.iqacapp.models.User;
import com.ptuniv.iqacapp.models.UserRole;
import java.util.HashMap;
import java.util.Map;

public class RegisterFragment extends Fragment {

    private FragmentRegisterBinding binding;
    private FirebaseAuth mAuth;
    private DatabaseReference mDatabase;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentRegisterBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        mAuth = FirebaseAuth.getInstance();
        mDatabase = FirebaseDatabase.getInstance().getReference();

        setupRoleSpinner();

        binding.btnRegister.setOnClickListener(v -> {
            String name = binding.etName.getText().toString();
            String email = binding.etEmail.getText().toString();
            String password = binding.etPassword.getText().toString();
            String roleStr = binding.spinnerRoles.getText().toString();

            if (!name.isEmpty() && !email.isEmpty() && !password.isEmpty()) {
                mAuth.createUserWithEmailAndPassword(email, password)
                        .addOnCompleteListener(task -> {
                            if (task.isSuccessful()) {
                                String userId = mAuth.getCurrentUser().getUid();
                                UserRole role = UserRole.valueOf(roleStr.toUpperCase().replace(" ", "_"));
                                saveUserToFirebase(userId, name, email, role);
                            } else {
                                Toast.makeText(getContext(), "Registration Failed: " + task.getException().getMessage(), Toast.LENGTH_SHORT).show();
                            }
                        });
            } else {
                Toast.makeText(getContext(), "Please fill all fields", Toast.LENGTH_SHORT).show();
            }
        });

        binding.btnBackToLogin.setOnClickListener(v -> 
            Navigation.findNavController(view).popBackStack()
        );
    }

    private void setupRoleSpinner() {
        String[] roles = {"Student", "Faculty", "Admin"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(requireContext(), android.R.layout.simple_dropdown_item_1line, roles);
        binding.spinnerRoles.setAdapter(adapter);
    }

    private void saveUserToFirebase(String userId, String name, String email, UserRole role) {
        Map<String, Object> userValues = new HashMap<>();
        userValues.put("name", name);
        userValues.put("email", email);
        userValues.put("role", role.name());

        mDatabase.child("users").child(userId).setValue(userValues)
                .addOnSuccessListener(aVoid -> {
                    Toast.makeText(getContext(), "Registration Successful", Toast.LENGTH_SHORT).show();
                    Navigation.findNavController(requireView()).navigate(R.id.nav_home);
                })
                .addOnFailureListener(e -> Toast.makeText(getContext(), "Error saving user data", Toast.LENGTH_SHORT).show());
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
