package com.ptuniv.iqacapp.data;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;
import com.ptuniv.iqacapp.models.Document;
import java.util.List;

@Dao
public interface DocumentDao {
    @Insert
    void insert(Document document);

    @Update
    void update(Document document);

    @Delete
    void delete(Document document);

    @Query("SELECT * FROM documents WHERE type = :type ORDER BY uploadDate DESC")
    LiveData<List<Document>> getDocumentsByType(String type);

    @Query("SELECT * FROM documents ORDER BY uploadDate DESC")
    LiveData<List<Document>> getAllDocuments();
}
