package com.ptuniv.iqacapp.data;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;
import com.ptuniv.iqacapp.models.Committee;
import java.util.List;

@Dao
public interface CommitteeDao {
    @Insert
    void insert(Committee committee);

    @Update
    void update(Committee committee);

    @Delete
    void delete(Committee committee);

    @Query("SELECT * FROM committees WHERE department = :dept ORDER BY year DESC")
    LiveData<List<Committee>> getCommitteesByDepartment(String dept);

    @Query("SELECT * FROM committees ORDER BY department ASC, year DESC")
    LiveData<List<Committee>> getAllCommittees();
}
