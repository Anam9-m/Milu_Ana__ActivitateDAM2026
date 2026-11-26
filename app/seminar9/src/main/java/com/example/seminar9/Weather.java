package com.example.seminar9;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Weather extends AppCompatActivity {

    String apiKey = "";

    EditText etNume;
    Spinner spnOptiuni;
    Button btnCauta;
    TextView tvRezultat;

    ExecutorService executor = Executors.newSingleThreadExecutor();
    Handler handler = new Handler(Looper.getMainLooper());

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_weather);

        etNume = findViewById(R.id.etNume);
        spnOptiuni = findViewById(R.id.spnOptiuni);
        btnCauta = findViewById(R.id.btnCauta);
        tvRezultat = findViewById(R.id.tvRezultat);

        btnCauta.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String oras = etNume.getText().toString();

                String metoda;
                if (spnOptiuni.getSelectedItemPosition() == 0) {
                    metoda = "1day";
                } else {
                    metoda = "5day";
                }

                executor.execute(new Runnable() {
                    @Override
                    public void run() {
                        try {
                            String link1 = "https://dataservice.accuweather.com/locations/v1/cities/search?q=" + oras;
                            JSONArray vector = new JSONArray(descarca(link1));
                            JSONObject obiect = vector.getJSONObject(0);
                            String cheieOras = obiect.getString("Key");

                            String link2 = "https://dataservice.accuweather.com/forecasts/v1/daily/" + metoda + "/" + cheieOras + "?metric=true";
                            JSONObject raspuns = new JSONObject(descarca(link2));
                            JSONArray zile = raspuns.getJSONArray("DailyForecasts");

                            String text = "Cheie oras: " + cheieOras + "\n";
                            for (int i = 0; i < zile.length(); i++) {
                                JSONObject zi = zile.getJSONObject(i);
                                JSONObject temperatura = zi.getJSONObject("Temperature");
                                double min = temperatura.getJSONObject("Minimum").getDouble("Value");
                                double max = temperatura.getJSONObject("Maximum").getDouble("Value");
                                text = text + "Ziua " + (i + 1) + ": min " + min + "°C, max " + max + "°C\n";
                            }

                            String rezultat = text;
                            handler.post(new Runnable() {
                                @Override
                                public void run() {
                                    tvRezultat.setText(rezultat);
                                }
                            });
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                });
            }
        });
    }

    String descarca(String link) throws Exception {
        URL url = new URL(link);
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
        conn.setRequestProperty("Authorization", "Bearer " + apiKey);
        BufferedReader reader = new BufferedReader(new InputStreamReader(conn.getInputStream()));
        StringBuilder builder = new StringBuilder();
        String linie;
        while ((linie = reader.readLine()) != null) {
            builder.append(linie);
        }
        reader.close();
        return builder.toString();
    }
}