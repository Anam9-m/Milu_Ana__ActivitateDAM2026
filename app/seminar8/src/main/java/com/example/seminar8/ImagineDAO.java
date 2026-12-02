package com.example.seminar8;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import java.util.List;

@Dao
public interface ImagineDAO {

    @Insert
    long insert(ImaginiMagazin imagine);

    @Query("SELECT * FROM imagini")
    List<ImaginiMagazin> getAll();

    @Query("SELECT COUNT(*) FROM imagini")
    int count();
}