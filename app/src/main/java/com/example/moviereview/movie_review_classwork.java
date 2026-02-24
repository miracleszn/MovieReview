package com.example.moviereview;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RatingBar;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class movie_review_classwork extends AppCompatActivity {

    EditText movie_name, year, duration, write_review, starring, director;

    Spinner movie_genre;




    RatingBar ratingBar;

    Button btnShared, btnView;

    String str_movie_name, str_movie_genre, str_write_review, str_starring,
            str_director;

    String str_year;

    String int_duration;

    Float rating;

//    TextView view_movie_name, view_genre, view_year, view_duration, view_write_review, view_starring, view_director, view_rating;

    SharedPreferences sp;



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_movie_review_classwork);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);


            return insets;
        });

        movie_name = findViewById(R.id.movie_name);
        movie_genre = findViewById(R.id.movie_genre);
        year = findViewById(R.id.year);
        duration = findViewById(R.id.duration);
        write_review = findViewById(R.id.write_review);
        starring = findViewById(R.id.starring);
        director = findViewById(R.id.director);
        ratingBar = findViewById(R.id.ratingBar);
        btnShared = findViewById(R.id.btnShared);
        btnView = findViewById(R.id.btnView);

        btnShared.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                str_movie_name = movie_name.getText().toString();
                str_movie_genre = movie_genre.getSelectedItem().toString();
                str_year = year.getText().toString();
                int_duration = duration.getText().toString();
                str_write_review = write_review.getText().toString();
                str_starring = starring.getText().toString();
                str_director = director.getText().toString();
                rating = ratingBar.getRating();

                sp = getSharedPreferences("CoursePref", MODE_PRIVATE);

                SharedPreferences.Editor editor = sp.edit();

                editor.putString("str_movie_name", str_movie_name);
                editor.putString("str_movie_genre", str_movie_genre);
                editor.putString("str_year", str_year );
                editor.putString("int_duration", int_duration);
                editor.putString("str_write_review", str_write_review);
                editor.putString("str_starring", str_starring);
                editor.putString("str_director", str_director);
                editor.putFloat("rating", rating);

//                System.out.println(str_year);
                editor.commit();

                Toast.makeText(movie_review_classwork.this, "Preference Saved Successfully", Toast.LENGTH_SHORT).show();
                Toast.makeText(movie_review_classwork.this, "Preference Saved Successfully" + " " + str_year, Toast.LENGTH_SHORT).show();

            }
        });

                btnView.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        Intent viewPrefIntent = new Intent(movie_review_classwork.this, SharedPref.class);
                        startActivity(viewPrefIntent);
                    }
                });





//        view_movie_name = findViewById(R.id.view_movie_name);
//        view_genre = findViewById(R.id.view_genre);
//        view_year = findViewById(R.id.view_year);
//        view_duration = findViewById(R.id.view_duration);
//        view_write_review = findViewById(R.id.view_write_review);
//        view_starring = findViewById(R.id.view_starring);
//        view_director = findViewById(R.id.view_director);
//        view_rating = findViewById(R.id.view_rating);


//        btnSave.setOnClickListener(view -> {
//            try {
//                //the text you typed into the EditText Component
//                //of your design e.g the movie name "The Of War!"
//                str_movie_name = movie_name.getText().toString();
//                str_movie_genre = movie_genre.getSelectedItem().toString();
//                str_year = year.getText().toString();
//                int_duration = duration.getText().toString();
//                str_write_review = write_review.getText().toString();
//                str_starring = starring.getText().toString();
//                str_director = director.getText().toString();
//                rating = ratingBar.getRating();
//
//
//
//
//                if( str_movie_name.equalsIgnoreCase("")
//                        || str_year.equalsIgnoreCase("")
//                        || int_duration.equalsIgnoreCase("")
//                        || str_write_review.equalsIgnoreCase("")
//                        || str_starring.equalsIgnoreCase("")
//                        || str_director.equalsIgnoreCase("")
//                        ||str_movie_genre.equalsIgnoreCase("")
//                )
//                {
//                    Toast.makeText(movie_review_classwork.this,
//                            "Input Required",
//                            Toast.LENGTH_LONG).show();
//                }
//                else
//                {
//                    Toast.makeText(movie_review_classwork.this,
//                            "Data Saved Successful",
//                            Toast.LENGTH_SHORT).show();
//
//                    view_movie_name.setText(str_movie_name);
//                    view_genre.setText(str_movie_genre);
//                    view_year.setText(str_year);
//                    view_duration.setText(int_duration);
//                    view_write_review.setText(str_write_review);
//                    view_starring.setText(str_starring);
//                    view_director.setText(str_director);
//                    view_rating.setText(String.valueOf(rating));
//
//                    Toast.makeText(this,str_movie_name+ " " + str_movie_genre+ " " + str_year + " " + str_director + " " + int_duration + " " + str_starring + " " + str_write_review, Toast.LENGTH_LONG).show();
//
//                    editor.putString("movie_title",str_movie_name);
//
//                }
//                Toast.makeText(movie_review_classwork.this,
//                        "Movie Data Saved",
//                        Toast.LENGTH_LONG).show();
//
////                    movie_name.setText("");
////                    year.setText("");
////                    duration.setText("");
////                    write_review.setText("");
////                    starring.setText("");
////                    director.setText("");
////                    ratingBar.setRating(0);
//
//            }
//            catch (Exception ex)
//            {
//                Toast.makeText(movie_review_classwork.this,
//                        ex.getMessage(),
//                        Toast.LENGTH_SHORT).show();
//
//                    movie_name.setText("");
//                    year.setText("");
//                    duration.setText("");
//                    write_review.setText("");
//                    starring.setText("");
//                    director.setText("");
//                    ratingBar.setRating(0);
//            }
//        });
    }
}