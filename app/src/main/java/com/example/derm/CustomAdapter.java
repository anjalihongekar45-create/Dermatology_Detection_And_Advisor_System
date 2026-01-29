package com.example.derm;


import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;

public class CustomAdapter extends ArrayAdapter<String> {
    private final Context context;
    private final String[] diseases;
    private final int[] images;

    public CustomAdapter(Context context, String[] diseases, int[] images) {
        super(context, R.layout.list_item, diseases);
        this.context = context;
        this.diseases = diseases;
        this.images = images;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null) {
            LayoutInflater inflater = LayoutInflater.from(context);
            convertView = inflater.inflate(R.layout.list_item, parent, false);
        }

        TextView diseaseName = convertView.findViewById(R.id.diseaseName);
        ImageView diseaseImage = convertView.findViewById(R.id.diseaseImage);

        diseaseName.setText(diseases[position]);
        diseaseImage.setImageResource(images[position]);

        return convertView;
    }
}