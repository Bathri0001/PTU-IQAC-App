package com.ptuniv.iqacapp.data;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;
import com.ptuniv.iqacapp.models.Meeting;
import java.util.List;

@Dao
public interface MeetingDao {
    @Insert
    void insert(Meeting meeting);

    @Update
    void update(Meeting meeting);

    @Delete
    void delete(Meeting meeting);

    @Query("SELECT * FROM meetings ORDER BY scheduledTime ASC")
    LiveData<List<Meeting>> getAllMeetings();
}
