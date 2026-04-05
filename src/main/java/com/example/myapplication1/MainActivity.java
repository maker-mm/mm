package com.example.myapplication1;

import android.os.Bundle;
import android.widget.ListView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        ListView listView = findViewById(R.id.animeListView);

        ArrayList<Anime> animeList = new ArrayList<>();
        animeList.add(new Anime("Наруто", "Сёнэн", "9.0"));
        animeList.add(new Anime("Твое имя", "Романтика", "9.5"));
        animeList.add(new Anime("Магическая битва", "Фэнтези", "8.8"));
        animeList.add(new Anime("Атака Титанов", "Драма", "9.3"));
        animeList.add(new Anime("Клинок рассекающий демонов", "Экшен", "8.9"));

        AnimeAdapter adapter = new AnimeAdapter(this, animeList);
        listView.setAdapter(adapter);
    }
}