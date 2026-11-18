package com.example.seminar8;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import java.util.List;

public class ImagineAdapter extends BaseAdapter {

    private Context ctx;
    private int resursaLayout;
    private List<ImaginiMagazin> lista = null;


    public ImagineAdapter(Context ctx, int resursaLayout, List<ImaginiMagazin> lista) {

        this.ctx = ctx;
        this.resursaLayout = resursaLayout;
        this.lista = lista;
    }


    @Override
    public int getCount() {
        return lista.size();
    }

    @Override
    public Object getItem(int position) {
        return lista.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }


    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        LayoutInflater inflater = LayoutInflater.from(ctx);
        View v = inflater.inflate(resursaLayout, parent, false);
        ImageView imagineIV = v.findViewById(R.id.ivImagine);
        TextView textTV = v.findViewById(R.id.imagineTV);
        ImaginiMagazin item = (ImaginiMagazin) getItem(position);

        textTV.setText(item.getTextAfisat());
        imagineIV.setImageBitmap(item.getImagine());

        return v;
    }
}
