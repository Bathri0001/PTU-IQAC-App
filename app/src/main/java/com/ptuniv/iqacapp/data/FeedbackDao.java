package com.ptuniv.iqacapp.data;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import com.ptuniv.iqacapp.models.Feedback;
import java.util.List;

@Dao
public interface FeedbackDao {
    @Insert
    void insert(Feedback feedback);

    @Delete
    void delete(Feedback feedback);

    @Query("SELECT * FROM feedbacks ORDER BY submittedAt DESC")
    LiveData<List<Feedback>> getAllFeedbacks();

    @Query("SELECT * FROM feedbacks WHERE formType = :type ORDER BY submittedAt DESC")
    LiveData<List<Feedback>> getFeedbacksByType(String type);
}
