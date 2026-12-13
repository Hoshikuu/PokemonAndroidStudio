package com.example.pokemon;

import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONArray;
import org.json.JSONException;

public class GenerationActivity extends AppCompatActivity {

    RecyclerView recyclerView;
    GenerationAdapter adapter;

    RequestQueue queue = null;

    String generation;
    String url;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_generation);

        url = getIntent().getStringExtra("url");
        generation = getIntent().getStringExtra("generation");
        if (generation != null) {
            generation = generation.replace("eration", "");
        }

        Toolbar toolbar = findViewById(R.id.toolbar_generation);
        if (toolbar != null) {
            setSupportActionBar(toolbar);
            if (getSupportActionBar() != null) {
                getSupportActionBar().setDisplayHomeAsUpEnabled(true);
                getSupportActionBar().setTitle(generation);
            }
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        recyclerView = findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        loadData();
    }

    public void loadData() {
        if (queue == null) {
            queue = Volley.newRequestQueue(this);
        }

        JsonObjectRequest request = new JsonObjectRequest(
                Request.Method.GET,
                url + "pokemon_by_gen.json",
                null,
                response -> {
                    try {
                        JSONArray jsonArray = response.getJSONArray(generation);

                        adapter = new GenerationAdapter(jsonArray, url);
                        recyclerView.setAdapter(adapter);
                    } catch (JSONException e) {
                        Toast.makeText(this, "Error al parsear JSON", Toast.LENGTH_SHORT).show();
                    }
                },
                volleyError -> {
                    Toast.makeText(this, volleyError.toString(), Toast.LENGTH_SHORT).show();
                }
        );

        queue.add(request);
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}