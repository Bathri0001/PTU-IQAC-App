package com.ptuniv.iqacapp.viewmodels;

import android.app.Application;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;
import com.ptuniv.iqacapp.data.IQACRepository;
import com.ptuniv.iqacapp.models.Announcement;
import com.ptuniv.iqacapp.models.Committee;
import com.ptuniv.iqacapp.models.Document;
import com.ptuniv.iqacapp.models.Feedback;
import com.ptuniv.iqacapp.models.User;
import com.ptuniv.iqacapp.models.UserRole;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class IQACViewModel extends AndroidViewModel {
    private final IQACRepository repository;
    private final MutableLiveData<User> currentUser = new MutableLiveData<>();
    private final MutableLiveData<Boolean> isInsideGeoFence = new MutableLiveData<>(false);
    private final MutableLiveData<List<Announcement>> firebaseAnnouncements = new MutableLiveData<>(new ArrayList<>());

    public IQACViewModel(@NonNull Application application) {
        super(application);
        repository = new IQACRepository(application);
        listenForAnnouncements();
        checkCurrentAuthStatus();
    }

    private void checkCurrentAuthStatus() {
        if (FirebaseAuth.getInstance().getCurrentUser() != null) {
            if (FirebaseAuth.getInstance().getCurrentUser().isAnonymous()) {
                currentUser.postValue(new User("guest@ptuniv.edu.in", "Guest User", UserRole.GUEST));
            } else {
                String email = FirebaseAuth.getInstance().getCurrentUser().getEmail();
                if (email != null) {
                    new Thread(() -> {
                        User user = repository.getUserByEmail(email);
                        if (user != null) currentUser.postValue(user);
                    }).start();
                }
            }
        }
    }

    private void listenForAnnouncements() {
        DatabaseReference ref = FirebaseDatabase.getInstance().getReference("announcements");
        ref.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                List<Announcement> list = new ArrayList<>();
                for (DataSnapshot ds : snapshot.getChildren()) {
                    Announcement a = ds.getValue(Announcement.class);
                    if (a != null) list.add(0, a);
                }
                firebaseAnnouncements.postValue(list);
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                Log.e("IQACViewModel", "Firebase load failed: " + error.getMessage());
            }
        });
    }

    public void login(String email, String name, UserRole role) {
        new Thread(() -> {
            User user = repository.getUserByEmail(email);
            if (user == null) {
                user = new User(email, name, role);
                repository.insertUser(user);
            }
            currentUser.postValue(user);
        }).start();
    }

    public void syncUserToFirebase(String uid, String email, UserRole role) {
        DatabaseReference mDatabase = FirebaseDatabase.getInstance().getReference();
        Map<String, Object> userUpdates = new HashMap<>();
        userUpdates.put("email", email);
        userUpdates.put("role", role.toString());

        mDatabase.child("users").child(uid).setValue(userUpdates)
            .addOnSuccessListener(aVoid -> login(email, "User", role))
            .addOnFailureListener(e -> login(email, "User", role));
    }

    public LiveData<User> getCurrentUser() { return currentUser; }
    public void setGeoFenceStatus(boolean inside) { isInsideGeoFence.setValue(inside); }
    public LiveData<Boolean> getGeoFenceStatus() { return isInsideGeoFence; }

    public boolean canPerformSensitiveAction() {
        User user = currentUser.getValue();
        if (user == null) return false;
        UserRole role = user.getRole();
        return role == UserRole.SUPER_ADMIN || role == UserRole.ADMIN || role == UserRole.FACULTY;
    }

    public boolean isSuperAdmin() {
        User user = currentUser.getValue();
        return user != null && user.getRole() == UserRole.SUPER_ADMIN;
    }

    // Dynamic Announcements
    public LiveData<List<Announcement>> getAnnouncements() { return firebaseAnnouncements; }
    public void addAnnouncement(Announcement announcement) {
        DatabaseReference ref = FirebaseDatabase.getInstance().getReference("announcements");
        ref.push().setValue(announcement);
    }

    // Required methods for Fragments
    public void addDocument(Document doc) { repository.insertDocument(doc); }
    public void deleteDocument(Document doc) { repository.deleteDocument(doc); }
    public LiveData<List<Document>> getDocuments(String type) { return repository.getDocumentsByType(type); }

    public void addCommittee(Committee committee) { repository.insertCommittee(committee); }
    public void deleteCommittee(Committee committee) { repository.deleteCommittee(committee); }
    public LiveData<List<Committee>> getCommitteesByDept(String dept) { return repository.getCommitteesByDept(dept); }

    public LiveData<List<Feedback>> getAllFeedbacks() { return repository.getAllFeedbacks(); }
    public void submitFeedback(Feedback feedback) { repository.insertFeedback(feedback); }
}
