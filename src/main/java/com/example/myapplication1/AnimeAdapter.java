package com.example.myapplication1;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;
import java.util.List;

    public class AnimeAdapter extends ArrayAdapter<Anime> {
        public AnimeAdapter(Context context, List<Anime> animeList) {
            super(context, 0, animeList);
        }

        @Override
        public View getView(int position, View convertView, ViewGroup parent) {
            if (convertView == null) {
                convertView = LayoutInflater.from(getContext()).inflate(R.layout.item_anime, parent, false);
            }
            Anime anime = getItem(position);
            ((TextView) convertView.findViewById(R.id.textTitle)).setText(anime.getTitle());
            ((TextView) convertView.findViewById(R.id.textGenre)).setText(anime.getGenre());
            ((TextView) convertView.findViewById(R.id.textRating)).setText("⭐️ " + anime.getRating());
            return convertView;
        }
    }

