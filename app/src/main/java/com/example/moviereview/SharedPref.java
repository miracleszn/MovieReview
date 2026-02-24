package com.example.moviereview;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class SharedPref extends AppCompatActivity {

    ImageButton btnBack;
    TextView view_movie_name, view_genre, view_year, view_duration, view_write_review, view_starring, view_director, view_rating;

    SharedPreferences sp;

    String str_movie_name, str_movie_genre, str_write_review, str_starring,
            str_director;

    String str_year;

    String int_duration;

    Float rating;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_shared_pref);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);

            btnBack = findViewById(R.id.btnBack);

            btnBack.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    Intent page1 = new Intent(SharedPref.this, movie_review_classwork.class);
                    startActivity(page1);
                }
            });

            view_movie_name = findViewById(R.id.view_movie_name);
            view_genre = findViewById(R.id.view_genre);
            view_year = findViewById(R.id.view_year);
            view_duration = findViewById(R.id.view_duration);
            view_write_review = findViewById(R.id.view_write_review);
            view_starring = findViewById(R.id.view_starring);
            view_director = findViewById(R.id.view_director);
            view_rating = findViewById(R.id.view_rating);

            sp = getApplicationContext().getSharedPreferences("CoursePref", MODE_PRIVATE);

            str_movie_name = sp.getString("str_movie_name", "");
            str_movie_genre = sp.getString("str_movie_genre", "");
            str_year = sp.getString("str_year", "");
            int_duration = sp.getString("int_duration", "");
            str_write_review = sp.getString("str_write_review", "");
            str_starring = sp.getString("str_starring", "");
            str_director = sp.getString("str_director", "");
            rating = sp.getFloat("rating", 0);

            view_movie_name.setText(str_movie_name);
            view_genre.setText(str_movie_genre);
            view_year.setText(str_year);
            view_duration.setText(int_duration);
            view_write_review.setText(str_write_review);
            view_starring.setText(str_starring);
            view_director.setText(str_director);
            view_rating.setText(String.valueOf(rating));

            return insets;
        });





    }
}