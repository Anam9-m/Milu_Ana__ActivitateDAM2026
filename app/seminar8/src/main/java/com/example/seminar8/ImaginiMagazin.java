package com.example.seminar8;
import android.graphics.Bitmap;
import androidx.room.Entity;
import androidx.room.Ignore;
import androidx.room.PrimaryKey;

@Entity(tableName = "imagini")
public class ImaginiMagazin {

    @PrimaryKey(autoGenerate = true)
    private long id;
    private String urlImagine;
    private String textAfisat;
    private String link;

    @Ignore
    private Bitmap imagine;

    public ImaginiMagazin() { }

    @Ignore
    public ImaginiMagazin(String urlImagine, String textAfisat, String link) {
        this.urlImagine = urlImagine;
        this.textAfisat = textAfisat;
        this.link = link;
    }

    public long getId() { return id; }
    public void setId(long id) { this.id = id; }
    public String getUrlImagine() { return urlImagine; }
    public void setUrlImagine(String urlImagine) { this.urlImagine = urlImagine; }
    public String getTextAfisat() { return textAfisat; }
    public void setTextAfisat(String textAfisat) { this.textAfisat = textAfisat; }
    public String getLink() { return link; }
    public void setLink(String link) { this.link = link; }
    public Bitmap getImagine() { return imagine; }
    public void setImagine(Bitmap imagine) { this.imagine = imagine; }
}