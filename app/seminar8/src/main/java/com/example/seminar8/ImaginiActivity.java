package com.example.seminar8;

import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

public class ImaginiActivity extends AppCompatActivity {
    private List<Bitmap> imagini = new ArrayList<>();
    private List<ImaginiMagazin> lista = null;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_imagini);

        ListView lvImagini =findViewById(R.id.lvImgagini);

        List<String>linkuriImagini=new ArrayList<>();
        linkuriImagini.add("https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcTHcupIOWZoSfYBRIk5FxZe7iYQ8zu1k3BR-3a5wPOvOw&s=10");
        linkuriImagini.add("https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcTwgDaUHfA-3o8wJXJbFyr0KKtSk8edPvlnDsNamHBdqA&s=10");
        linkuriImagini.add("https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcRAkYCuEMsKfu82MWEmr6NIYgikQNMDQXZK9VGhePFo9A&s=10");
        linkuriImagini.add("https://storage0.dms.mpinteractiv.ro/media/1/1481/21335/23252820/1/mall-in-romania-mei-the-mall-effect-index-2026.jpg");
        linkuriImagini.add("https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcSoszrHl7pC_GtTNmvse_AMwmqGAbkE_15lDWHyL1q7jA&s=10");


        Executor executor= Executors.newSingleThreadExecutor();
        Handler handler=new Handler(Looper.myLooper());

        executor.execute(new Runnable() {
            @Override
            public void run() {
                for (String link : linkuriImagini) {
                    HttpURLConnection conn = null;
                    try {
                        URL url = new URL(link);
                        conn = (HttpURLConnection) url.openConnection();
                        InputStream is = conn.getInputStream();
                        imagini.add(BitmapFactory.decodeStream(is));
                    } catch (Exception e) {
                       imagini.add(null);
                    } finally {
                        if (conn != null) {
                            conn.disconnect();
                        }
                    }
                }


                handler.post(new Runnable() {
                    @Override
                    public void run() {
                        lista = new ArrayList<>();
                        lista.add(new ImaginiMagazin("Supermarket - magazin mare cu produse alimentare",
                                imagini.get(0), "https://en.wikipedia.org/wiki/Supermarket"));
                        lista.add(new ImaginiMagazin("Hipermarket - supermarket foarte mare",
                                imagini.get(1), "https://en.wikipedia.org/wiki/Hypermarket"));
                        lista.add(new ImaginiMagazin("Farmacie - magazin de medicamente",
                                imagini.get(2), "https://en.wikipedia.org/wiki/Pharmacy"));
                        lista.add(new ImaginiMagazin("Mall - centru comercial",
                                imagini.get(3), "https://en.wikipedia.org/wiki/Shopping_mall"));
                        lista.add(new ImaginiMagazin("Magazin de cartier",
                                imagini.get(4), "https://en.wikipedia.org/wiki/Convenience_store"));

                        ImagineAdapter adapter = new ImagineAdapter(getApplicationContext(), R.layout.imagini_layout, lista);
                        lvImagini.setAdapter(adapter);
                    }
                });
            }
        });

        lvImagini.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {
                Intent it = new Intent(getApplicationContext(), WebViewActivity.class);
                it.putExtra("link", lista.get(i).getLink());
                startActivity(it);
            }
        });

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}