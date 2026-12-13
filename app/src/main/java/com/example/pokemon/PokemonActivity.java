package com.example.pokemon;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

import com.android.volley.RequestQueue;
import com.android.volley.toolbox.ImageRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONException;
import org.json.JSONObject;

public class PokemonActivity extends AppCompatActivity {

    RequestQueue queue = null;
    String url;

    JSONObject pokemon;

    ImageView pokemon_image;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_pokemon);

        String pokemonString = getIntent().getStringExtra("pokemon");
        url = getIntent().getStringExtra("url");

        try {
            pokemon = new JSONObject(pokemonString);
        } catch (JSONException e) {
            Toast.makeText(this, "Error al parsear JSON de Pokemon", Toast.LENGTH_SHORT).show();
        }

        Toolbar toolbar = findViewById(R.id.toolbar_pokemon);
        if (toolbar != null) {
            setSupportActionBar(toolbar);
            if (getSupportActionBar() != null) {
                getSupportActionBar().setDisplayHomeAsUpEnabled(true);
                getSupportActionBar().setTitle(pokemon.optString("name"));
            }
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        pokemon_image = findViewById(R.id.pokemon_image);

        loadData();
    }

    public void loadData() {
        if (queue == null) {
            queue = Volley.newRequestQueue(this);
        }

        ImageRequest request = new ImageRequest(
                url + "pokemons_images/pokemons/" + pokemon.optString("id") + ".png",
                bitmap -> {
                    pokemon_image.setImageBitmap(bitmap);
                },
                1024, 1024,
                ImageView.ScaleType.CENTER,
                Bitmap.Config.RGB_565,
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