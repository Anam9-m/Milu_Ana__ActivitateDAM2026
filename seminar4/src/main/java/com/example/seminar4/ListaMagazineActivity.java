package com.example.seminar4;

import android.content.Intent;
import android.os.Bundle;

import android.widget.ListView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;


public class ListaMagazineActivity extends AppCompatActivity {


  private int idModificat=0;
  private MagazinAdapter adapter=null;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_lista_magazine);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        ListView lvMagazine = findViewById(R.id.lvMagazine);

        adapter = new MagazinAdapter(MainActivity.magazine, getApplicationContext(), R.layout.row_magazin);
        lvMagazine.setAdapter(adapter);

        lvMagazine.setOnItemClickListener((parent, view, position, id) -> {
            Magazin magazin = MainActivity.magazine.get(position);
            Toast.makeText(this, magazin.toString(), Toast.LENGTH_LONG).show();
        });

        lvMagazine.setOnItemClickListener((parent, view, position, id) -> {
            Intent intentModifica = new Intent(getApplicationContext(), AdaugaMagazinActivity.class);
            intentModifica.putExtra("magazin", MainActivity.magazine.get(position));
            idModificat = position;
            startActivityForResult(intentModifica, 209);
            Toast.makeText(this, MainActivity.magazine.get(position).toString(), Toast.LENGTH_SHORT).show();
        });
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (resultCode == RESULT_OK) {
            if (requestCode == 209) {
                MainActivity.magazine.set(idModificat, data.getParcelableExtra("magazin"));
                adapter.notifyDataSetChanged();
            }
        }
    }
}