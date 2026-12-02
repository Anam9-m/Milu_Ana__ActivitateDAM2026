package com.example.seminar8;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import java.util.List;

public class ImagineAdapter extends ArrayAdapter<ImaginiMagazin> {

    private final Context ctx;
    private final int resursaLayout;

    public ImagineAdapter(Context ctx, int resursaLayout, List<ImaginiMagazin> lista) {
        super(ctx, resursaLayout, lista);
        this.ctx = ctx;
        this.resursaLayout = resursaLayout;
    }

    @NonNull
    @Override
    public View getView(int position, View convertView, @NonNull ViewGroup parent) {
        View v = convertView;
        if (v == null) {
            v = LayoutInflater.from(ctx).inflate(resursaLayout, parent, false);
        }
        ImageView imagineIV = v.findViewById(R.id.ivImagine);
        TextView textTV = v.findViewById(R.id.tvText);
        ImaginiMagazin item = getItem(position);

        textTV.setText(item.getTextAfisat());
        if (item.getImagine() != null) {
            imagineIV.setImageBitmap(item.getImagine());
        } else {
            imagineIV.setImageResource(android.R.drawable.ic_menu_gallery);
        }
        return v;
    }
}