package com.example.derm;


import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class LanguageAdapter extends RecyclerView.Adapter<LanguageAdapter.LanguageViewHolder> {

    private List<String> languages;
    private String selectedLanguage;
    private OnLanguageSelectedListener listener;

    public interface OnLanguageSelectedListener {
        void onLanguageSelected(String language);
    }

    public LanguageAdapter(List<String> languages, String selectedLanguage, OnLanguageSelectedListener listener) {
        this.languages = languages;
        this.selectedLanguage = selectedLanguage;
        this.listener = listener;
    }

    @NonNull
    @Override
    public LanguageViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.language_list_item, parent, false);
        return new LanguageViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull LanguageViewHolder holder, int position) {
        String language = languages.get(position);
        holder.tvLanguage.setText(language);
        holder.imgCheck.setVisibility(language.equals(selectedLanguage) ? View.VISIBLE : View.GONE);

        holder.itemView.setOnClickListener(v -> listener.onLanguageSelected(language));
    }

    @Override
    public int getItemCount() {
        return languages.size();
    }

    public static class LanguageViewHolder extends RecyclerView.ViewHolder {
        TextView tvLanguage;
        ImageView imgCheck;

        public LanguageViewHolder(View itemView) {
            super(itemView);
            tvLanguage = itemView.findViewById(R.id.tvLanguage);
            imgCheck = itemView.findViewById(R.id.imgCheck);
        }
    }
}
