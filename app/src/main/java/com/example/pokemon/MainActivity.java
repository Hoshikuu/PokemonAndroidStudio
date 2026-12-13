package com.example.pokemon;

import android.content.Intent;
import android.graphics.Bitmap;
import android.media.Image;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

import com.android.volley.RequestQueue;
import com.android.volley.toolbox.ImageRequest;
import com.android.volley.toolbox.Volley;

import java.nio.channels.InterruptedByTimeoutException;
import java.util.HashMap;

public class MainActivity extends AppCompatActivity {

    RequestQueue queue = null;

    String url = "https://www.vidalibarraquer.cat/android/flutter/";

    HashMap<String, ImageView> imageViews = new HashMap<>();
    int n_generations = 7;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_main);

        Toolbar toolbar = findViewById(R.id.toolbar_main);
        if (toolbar != null) {
            setSupportActionBar(toolbar);
            if (getSupportActionBar() != null) {
                getSupportActionBar().setTitle("Pokemon");
            }
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        for (int i = 0; i < n_generations; i++) {
            int id = getResources().getIdentifier("generation" + String.valueOf(i+1), "id", getPackageName());
            imageViews.put("generation" + String.valueOf(i+1), findViewById(id));
        }

        loadData();
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        MenuInflater inflater =getMenuInflater();
        inflater.inflate(R.menu.menu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        if (item.getItemId() == R.id.settings) {
            Intent intent = new Intent(this, PreferencesActivity.class);
            startActivity(intent);
        }
        return super.onOptionsItemSelected(item);
    }

    public void loadData() {
        if (queue == null) {
            queue = Volley.newRequestQueue(this);
        }

        for (String name : imageViews.keySet()) {
            ImageRequest request = new ImageRequest(
                    url + name + ".png",
                    bitmap -> {
                        ImageView imageView = imageViews.get(name);
                        if (imageView != null) {
                            imageView.setImageBitmap(bitmap);

                            imageView.setOnClickListener(v -> {
                                Intent intent = new Intent(this, GenerationActivity.class);
                                intent.putExtra("url", url);
                                intent.putExtra("generation", name);
                                startActivity(intent);
                            });
                        }
                    },
                    250, 250,
                    ImageView.ScaleType.CENTER,
                    Bitmap.Config.RGB_565,
                    volleyError -> {
                        Toast.makeText(this, volleyError.toString(), Toast.LENGTH_SHORT).show();
                    }
            );

            queue.add(request);
        }
    }
}