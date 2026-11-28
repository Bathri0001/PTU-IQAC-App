package com.ptuniv.iqacapp.activities;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.biometric.BiometricPrompt;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.ViewModelProvider;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseAuthInvalidCredentialsException;
import com.google.firebase.auth.FirebaseAuthInvalidUserException;
import com.google.firebase.auth.FirebaseUser;
import com.ptuniv.iqacapp.MainActivity;
import com.ptuniv.iqacapp.databinding.ActivityLoginBinding;
import com.ptuniv.iqacapp.models.UserRole;
import com.ptuniv.iqacapp.viewmodels.IQACViewModel;

import java.util.Objects;
import java.util.concurrent.Executor;

public class LoginActivity extends AppCompatActivity {

    private ActivityLoginBinding binding;
    private IQACViewModel viewModel;
    private Executor executor;
    private BiometricPrompt biometricPrompt;
    private BiometricPrompt.PromptInfo promptInfo;
    private FirebaseAuth mAuth;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityLoginBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        mAuth = FirebaseAuth.getInstance();
        viewModel = new ViewModelProvider(this).get(IQACViewModel.class);

        setupRoleSpinner();
        setupBiometrics();

        binding.btnLogin.setOnClickListener(v -> {
            String email = binding.etEmail.getText().toString().trim();
            String password = binding.etPassword.getText().toString().trim();
            String roleStr = binding.spinnerRoles.getText().toString();
            
            if (!email.isEmpty() && !password.isEmpty()) {
                loginOrRegister(email, password, roleStr);
            } else {
                Toast.makeText(this, "Please enter email and password", Toast.LENGTH_SHORT).show();
            }
        });

        binding.btnGuest.setOnClickListener(v -> loginAsGuest());

        binding.btnFingerprint.setOnClickListener(v -> biometricPrompt.authenticate(promptInfo));
    }

    private void loginOrRegister(String email, String password, String roleStr) {
        binding.btnLogin.setEnabled(false);
        mAuth.signInWithEmailAndPassword(email, password)
                .addOnCompleteListener(this, task -> {
                    if (task.isSuccessful()) {
                        FirebaseUser user = mAuth.getCurrentUser();
                        handlePostLogin(user, roleStr);
                    } else {
                        Exception exception = task.getException();
                        if (exception instanceof FirebaseAuthInvalidUserException) {
                            // User does not exist, try to register
                            registerUser(email, password, roleStr);
                        } else if (exception instanceof FirebaseAuthInvalidCredentialsException) {
                            // Wrong password or invalid email format
                            binding.btnLogin.setEnabled(true);
                            Toast.makeText(LoginActivity.this, "Invalid credentials. Please check your email and password.", Toast.LENGTH_SHORT).show();
                        } else {
                            binding.btnLogin.setEnabled(true);
                            Toast.makeText(LoginActivity.this, "Login failed: " + (exception != null ? exception.getMessage() : "Unknown error"), Toast.LENGTH_SHORT).show();
                        }
                    }
                });
    }

    private void registerUser(String email, String password, String roleStr) {
        mAuth.createUserWithEmailAndPassword(email, password)
                .addOnCompleteListener(this, task -> {
                    binding.btnLogin.setEnabled(true);
                    if (task.isSuccessful()) {
                        FirebaseUser user = mAuth.getCurrentUser();
                        handlePostLogin(user, roleStr);
                    } else {
                        Toast.makeText(LoginActivity.this, "Registration failed: " + Objects.requireNonNull(task.getException()).getMessage(),
                                Toast.LENGTH_SHORT).show();
                    }
                });
    }

    private void loginAsGuest() {
        viewModel.login("guest@ptuniv.edu.in", "Guest User", UserRole.GUEST);
        navigateToMain();
    }

    private void handlePostLogin(FirebaseUser firebaseUser, String roleStr) {
        if (firebaseUser != null) {
            UserRole role = UserRole.valueOf(roleStr.toUpperCase().replace(" ", "_"));
            viewModel.syncUserToFirebase(firebaseUser.getUid(), firebaseUser.getEmail(), role);
            navigateToMain();
        }
    }

    private void setupRoleSpinner() {
        String[] roles = {"Student", "Faculty", "Admin", "Super Admin"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_dropdown_item_1line, roles);
        binding.spinnerRoles.setAdapter(adapter);
        binding.spinnerRoles.setText(roles[0], false);
    }

    private void setupBiometrics() {
        executor = ContextCompat.getMainExecutor(this);
        biometricPrompt = new BiometricPrompt(this, executor, new BiometricPrompt.AuthenticationCallback() {
            @Override
            public void onAuthenticationSucceeded(@NonNull BiometricPrompt.AuthenticationResult result) {
                super.onAuthenticationSucceeded(result);
                if (mAuth.getCurrentUser() != null) {
                    navigateToMain();
                } else {
                    Toast.makeText(LoginActivity.this, "Please login with password first to enable biometrics", Toast.LENGTH_SHORT).show();
                }
            }
        });

        promptInfo = new BiometricPrompt.PromptInfo.Builder()
                .setTitle("PTU IQAC Secure Login")
                .setNegativeButtonText("Cancel")
                .build();
    }

    private void navigateToMain() {
        startActivity(new Intent(this, MainActivity.class));
        finish();
    }
}
