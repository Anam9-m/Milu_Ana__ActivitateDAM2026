package com.example.seminar8;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class AdaugaActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_adauga2);

        EditText etUrl = findViewById(R.id.etUrlImagine);
        EditText etText = findViewById(R.id.etText);
        EditText etLink = findViewById(R.id.etLink);
        Button btnSalveaza = findViewById(R.id.btnSalveaza);

        btnSalveaza.setOnClickListener(v -> {
            String url = etUrl.getText().toString().trim();
            String text = etText.getText().toString().trim();
            String link = etLink.getText().toString().trim();

            if (url.isEmpty() || text.isEmpty() || link.isEmpty()) {
                Toast.makeText(this, "Completeaza toate campurile", Toast.LENGTH_SHORT).show();
                return;
            }

            ImaginiMagazin item = new ImaginiMagazin(url, text, link);
            AppDatabase.getInstance(this).imagineDAO().insert(item);

            Toast.makeText(this, "Imagine salvata", Toast.LENGTH_SHORT).show();
            finish();
        });
    }
}