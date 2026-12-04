package com.example.seminar8;

import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ImaginiActivity extends AppCompatActivity {

    private final List<ImaginiMagazin> lista = new ArrayList<>();
    private final Map<String, Bitmap> cache = new ConcurrentHashMap<>();
    private final ExecutorService executor = Executors.newSingleThreadExecutor();
    private final Handler handler = new Handler(Looper.getMainLooper());
    private ImagineAdapter adapter;
    private ImagineDAO dao;
    private EditText etCautare;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_imagini);

        ListView lvImagini = findViewById(R.id.lvImagini);
        etCautare = findViewById(R.id.etCautare);
        Button btnCauta = findViewById(R.id.btnCauta);
        Button btnAdauga = findViewById(R.id.btnAdauga);
        Button btnStergeTot = findViewById(R.id.btnStergeTot);

        adapter = new ImagineAdapter(this, R.layout.imagini_layout, lista);
        lvImagini.setAdapter(adapter);

        dao = AppDatabase.getInstance(this).imagineDAO();
        if (dao.count() == 0) {
            adaugaImaginiInitiale();
        }

        btnAdauga.setOnClickListener(v ->
                startActivity(new Intent(this, AdaugaActivity.class)));

        btnCauta.setOnClickListener(v -> {
            String text = etCautare.getText().toString().trim();
            if (text.isEmpty()) {
                afiseaza(dao.getAll());
            } else {
                afiseaza(dao.getByText(text));
            }
        });

        btnStergeTot.setOnClickListener(v -> {
            dao.deleteAll();
            afiseaza(dao.getAll());
        });

        lvImagini.setOnItemClickListener((parent, view, position, id) -> {
            ImaginiMagazin item = lista.get(position);
            new AlertDialog.Builder(this)
                    .setTitle(item.getTextAfisat())
                    .setItems(new String[]{"Deschide pagina", "Modifica", "Sterge"}, (dialog, which) -> {
                        if (which == 0) {
                            Intent it = new Intent(this, WebViewActivity.class);
                            it.putExtra("link", item.getLink());
                            startActivity(it);
                        } else if (which == 1) {
                            modifica(item);
                        } else {
                            dao.delete(item);
                            afiseaza(dao.getAll());
                        }
                    })
                    .show();
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        afiseaza(dao.getAll());
        Toast.makeText(this, "Imagini in baza de date: " + dao.count(), Toast.LENGTH_SHORT).show();
    }

    private void adaugaImaginiInitiale() {
        dao.insert(new ImaginiMagazin(
                "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcTHcupIOWZoSfYBRIk5FxZe7iYQ8zu1k3BR-3a5wPOvOw&s=10",
                "Supermarket - magazin mare cu produse alimentare",
                "https://en.wikipedia.org/wiki/Supermarket"));
        dao.insert(new ImaginiMagazin(
                "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcTwgDaUHfA-3o8wJXJbFyr0KKtSk8edPvlnDsNamHBdqA&s=10",
                "Hipermarket - supermarket foarte mare",
                "https://en.wikipedia.org/wiki/Hypermarket"));
        dao.insert(new ImaginiMagazin(
                "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcRAkYCuEMsKfu82MWEmr6NIYgikQNMDQXZK9VGhePFo9A&s=10",
                "Farmacie - magazin de medicamente",
                "https://en.wikipedia.org/wiki/Pharmacy"));
        dao.insert(new ImaginiMagazin(
                "https://storage0.dms.mpinteractiv.ro/media/1/1481/21335/23252820/1/mall-in-romania-mei-the-mall-effect-index-2026.jpg",
                "Mall - centru comercial",
                "https://en.wikipedia.org/wiki/Shopping_mall"));
        dao.insert(new ImaginiMagazin(
                "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcSoszrHl7pC_GtTNmvse_AMwmqGAbkE_15lDWHyL1q7jA&s=10",
                "Magazin de cartier",
                "https://en.wikipedia.org/wiki/Convenience_store"));
    }

    private void modifica(ImaginiMagazin item) {
        EditText et = new EditText(this);
        et.setText(item.getTextAfisat());
        new AlertDialog.Builder(this)
                .setTitle("Modifica textul")
                .setView(et)
                .setPositiveButton("Salveaza", (d, w) -> {
                    item.setTextAfisat(et.getText().toString());
                    dao.update(item);
                    afiseaza(dao.getAll());
                })
                .setNegativeButton("Anuleaza", null)
                .show();
    }

    private void afiseaza(List<ImaginiMagazin> rezultat) {
        lista.clear();
        lista.addAll(rezultat);
        for (ImaginiMagazin item : lista) {
            item.setImagine(cache.get(item.getUrlImagine()));
        }
        adapter.notifyDataSetChanged();
        descarcaImagini();
    }

    private void descarcaImagini() {
        List<ImaginiMagazin> copie = new ArrayList<>(lista);
        executor.execute(() -> {
            for (ImaginiMagazin item : copie) {
                String url = item.getUrlImagine();
                if (!cache.containsKey(url)) {
                    Bitmap bitmap = descarca(url);
                    if (bitmap != null) {
                        cache.put(url, bitmap);
                    }
                }
            }
            handler.post(() -> {
                for (ImaginiMagazin item : lista) {
                    item.setImagine(cache.get(item.getUrlImagine()));
                }
                adapter.notifyDataSetChanged();
            });
        });
    }

    private Bitmap descarca(String adresa) {
        try {
            HttpURLConnection conn = (HttpURLConnection) new URL(adresa).openConnection();
            conn.setRequestProperty("User-Agent", "Mozilla/5.0");
            InputStream is = conn.getInputStream();
            Bitmap bitmap = BitmapFactory.decodeStream(is);
            is.close();
            conn.disconnect();
            return bitmap;
        } catch (Exception e) {
            return null;
        }
    }
}