package com.example.pokemon;

import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class GenerationAdapter extends RecyclerView.Adapter<GenerationAdapter.GenerationViewHolder> {

    JSONArray pokemons;
    String url;

    public GenerationAdapter(JSONArray pokemons, String url) {
        this.pokemons = pokemons;
        this.url = url;
    }

    public static class GenerationViewHolder extends RecyclerView.ViewHolder {

        TextView pokemon_id;
        TextView pokemon_name;

        public GenerationViewHolder(@NonNull View itemView, JSONArray pokemons, String url) {
            super(itemView);

            pokemon_id = itemView.findViewById(R.id.pokemon_id);
            pokemon_name = itemView.findViewById(R.id.pokemon_name);

            itemView.setOnClickListener(v -> {
                try {
                    JSONObject pokemon = pokemons.getJSONObject(getBindingAdapterPosition());
                    Intent intent = new Intent(v.getContext(), PokemonActivity.class);
                    intent.putExtra("pokemon", pokemon.toString());
                    intent.putExtra("url", url);
                    v.getContext().startActivity(intent);
                } catch (JSONException e) {
                    throw new RuntimeException(e);
                }
            });
        }
    }

    @NonNull
    @Override
    public GenerationViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View itemView = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_generation, parent, false);
        return new GenerationViewHolder(itemView, pokemons, url);
    }

    @Override
    public void onBindViewHolder(@NonNull GenerationViewHolder holder, int position) {
        try {
            JSONObject pokemon = pokemons.getJSONObject(position);

            String id = pokemon.optString("id");
            String name = pokemon.optString("name");

            holder.pokemon_id.setText(id);
            holder.pokemon_name.setText(name);
        } catch (JSONException e) {
            Toast.makeText(holder.itemView.getContext(), "Error al parsear JSON", Toast.LENGTH_SHORT).show();
        }
    }

    @Override
    public int getItemCount() {
        return pokemons.length();
    }
}
