package com.ptuniv.iqacapp.data;

import android.content.Context;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import androidx.room.TypeConverters;
import com.ptuniv.iqacapp.models.Announcement;
import com.ptuniv.iqacapp.models.Committee;
import com.ptuniv.iqacapp.models.Document;
import com.ptuniv.iqacapp.models.Feedback;
import com.ptuniv.iqacapp.models.Meeting;
import com.ptuniv.iqacapp.models.User;

@Database(entities = {User.class, Document.class, Committee.class, Feedback.class, Announcement.class, Meeting.class}, version = 4, exportSchema = false)
@TypeConverters({Converters.class})
public abstract class AppDatabase extends RoomDatabase {
    public abstract DocumentDao documentDao();
    public abstract CommitteeDao committeeDao();
    public abstract FeedbackDao feedbackDao();
    public abstract UserDao userDao();
    public abstract AnnouncementDao announcementDao();
    public abstract MeetingDao meetingDao();

    private static volatile AppDatabase INSTANCE;

    public static AppDatabase getDatabase(final Context context) {
        if (INSTANCE == null) {
            synchronized (AppDatabase.class) {
                if (INSTANCE == null) {
                    INSTANCE = Room.databaseBuilder(context.getApplicationContext(),
                                    AppDatabase.class, "iqac_database")
                            .fallbackToDestructiveMigration()
                            .build();
                }
            }
        }
        return INSTANCE;
    }
}
