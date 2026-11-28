package com.ptuniv.iqacapp.data;

import android.app.Application;
import androidx.lifecycle.LiveData;
import com.ptuniv.iqacapp.models.Announcement;
import com.ptuniv.iqacapp.models.Committee;
import com.ptuniv.iqacapp.models.Document;
import com.ptuniv.iqacapp.models.Feedback;
import com.ptuniv.iqacapp.models.Meeting;
import com.ptuniv.iqacapp.models.User;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class IQACRepository {
    private final DocumentDao documentDao;
    private final CommitteeDao committeeDao;
    private final FeedbackDao feedbackDao;
    private final UserDao userDao;
    private final AnnouncementDao announcementDao;
    private final MeetingDao meetingDao;
    private final ExecutorService executorService;

    public IQACRepository(Application application) {
        AppDatabase db = AppDatabase.getDatabase(application);
        documentDao = db.documentDao();
        committeeDao = db.committeeDao();
        feedbackDao = db.feedbackDao();
        userDao = db.userDao();
        announcementDao = db.announcementDao();
        meetingDao = db.meetingDao();
        executorService = Executors.newFixedThreadPool(4);
    }

    // User Operations
    public void insertUser(User user) { executorService.execute(() -> userDao.insert(user)); }
    public User getUserByEmail(String email) { return userDao.getUserByEmail(email); }
    public LiveData<List<User>> getAllUsers() { return userDao.getAllUsers(); }

    // Document Operations
    public void insertDocument(Document doc) { executorService.execute(() -> documentDao.insert(doc)); }
    public void updateDocument(Document doc) { executorService.execute(() -> documentDao.update(doc)); }
    public void deleteDocument(Document doc) { executorService.execute(() -> documentDao.delete(doc)); }
    public LiveData<List<Document>> getDocumentsByType(String type) { return documentDao.getDocumentsByType(type); }

    // Committee Operations
    public void insertCommittee(Committee committee) { executorService.execute(() -> committeeDao.insert(committee)); }
    public void updateCommittee(Committee committee) { executorService.execute(() -> committeeDao.update(committee)); }
    public void deleteCommittee(Committee committee) { executorService.execute(() -> committeeDao.delete(committee)); }
    public LiveData<List<Committee>> getCommitteesByDept(String dept) { return committeeDao.getCommitteesByDepartment(dept); }

    // Feedback Operations
    public void insertFeedback(Feedback feedback) { executorService.execute(() -> feedbackDao.insert(feedback)); }
    public LiveData<List<Feedback>> getAllFeedbacks() { return feedbackDao.getAllFeedbacks(); }

    // Announcement Operations
    public void insertAnnouncement(Announcement announcement) { executorService.execute(() -> announcementDao.insert(announcement)); }
    public void updateAnnouncement(Announcement announcement) { executorService.execute(() -> announcementDao.update(announcement)); }
    public void deleteAnnouncement(Announcement announcement) { executorService.execute(() -> announcementDao.delete(announcement)); }
    public LiveData<List<Announcement>> getAllAnnouncements() { return announcementDao.getAllAnnouncements(); }

    // Meeting Operations
    public void insertMeeting(Meeting meeting) { executorService.execute(() -> meetingDao.insert(meeting)); }
    public void updateMeeting(Meeting meeting) { executorService.execute(() -> meetingDao.update(meeting)); }
    public void deleteMeeting(Meeting meeting) { executorService.execute(() -> meetingDao.delete(meeting)); }
    public LiveData<List<Meeting>> getAllMeetings() { return meetingDao.getAllMeetings(); }
}
