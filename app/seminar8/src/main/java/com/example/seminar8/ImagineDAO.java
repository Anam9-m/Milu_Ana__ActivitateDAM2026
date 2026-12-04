package com.example.seminar8;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;
import java.util.List;

@Dao
public interface ImagineDAO {

    @Insert
    long insert(ImaginiMagazin imagine);

    @Query("SELECT * FROM imagini")
    List<ImaginiMagazin> getAll();

    @Query("SELECT * FROM imagini WHERE textAfisat LIKE '%' || :text || '%'")
    List<ImaginiMagazin> getByText(String text);

    @Update
    int update(ImaginiMagazin imagine);

    @Delete
    int delete(ImaginiMagazin imagine);

    @Query("DELETE FROM imagini")
    void deleteAll();

    @Query("SELECT COUNT(*) FROM imagini")
    int count();
}