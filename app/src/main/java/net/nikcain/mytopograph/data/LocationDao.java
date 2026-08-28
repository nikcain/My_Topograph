package net.nikcain.mytopograph.data;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

@Dao
public interface LocationDao {
    @Query("SELECT * FROM locations")
    LiveData<List<LocationItem>> getAllLocations();

    @Query("SELECT * FROM locations WHERE isSelected = 1")
    LiveData<List<LocationItem>> getSelectedLocations();

    @Insert
    void insert(LocationItem location);

    @Update
    void update(LocationItem location);

    @Delete
    void delete(LocationItem location);
}
