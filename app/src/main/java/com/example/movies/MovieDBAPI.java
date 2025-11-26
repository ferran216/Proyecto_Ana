package com.example.movies;

import android.net.Uri;
import android.util.Log;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.IOException;
import java.util.ArrayList;

public class MovieDBAPI {

    private final String BASE_URL = "https://api.themoviedb.org/3";
    private final String API_KEY = "d61a89a38224b77f95cea1062ca911b5"; // 🔹 Sustituye por tu API_KEY

    public ArrayList<Movie> getPeliculesMesVistes(String pais) throws IOException, JSONException {
        Uri builtUri = Uri.parse(BASE_URL)
                .buildUpon()
                .appendPath("discover")
                .appendPath("movie")
                .appendQueryParameter("region", pais)
                .appendQueryParameter("api_key", API_KEY)
                .build();
        String url = builtUri.toString();

        return doCall(url);
    }

    public ArrayList<Movie> getProximesEstrenes(String pais) throws IOException, JSONException {
        Uri builtUri = Uri.parse(BASE_URL)
                .buildUpon()
                .appendPath("movie")
                .appendPath("upcoming")
                .appendQueryParameter("region", pais)
                .appendQueryParameter("api_key", API_KEY)
                .build();
        String url = builtUri.toString();

        return doCall(url);
    }

    private ArrayList<Movie> doCall(String url) throws IOException, JSONException {
        String jsonResponse = HttpUtils.get(url);

        if (jsonResponse == null || jsonResponse.isEmpty()) {
            throw new IOException("Respuesta vacía del servidor");
        }

        Log.d("MovieDBAPI", "JSON recibido: " + jsonResponse);

        return processJson(jsonResponse);
    }

    private ArrayList<Movie> processJson(String jsonResponse) throws JSONException {
        ArrayList<Movie> movies = new ArrayList<>();

        JSONObject data = new JSONObject(jsonResponse);

        if (!data.has("results")) {
            throw new JSONException("No se encontró el array 'results' en el JSON");
        }

        JSONArray jsonMovies = data.getJSONArray("results");

        for (int i = 0; i < jsonMovies.length(); i++) {
            JSONObject jsonMovie = jsonMovies.getJSONObject(i);

            Movie movie = new Movie();
            movie.setTitle(jsonMovie.optString("title", "Títol desconegut"));
            movie.setReleaseDate(jsonMovie.optString("release_date", "----"));
            movie.setOverview(jsonMovie.optString("overview", "Sense descripció"));
            movie.setPosterPath(jsonMovie.optString("poster_path", ""));

            movies.add(movie);
        }

        if (movies.isEmpty()) {
            throw new JSONException("No se encontraron películas en 'results'");
        }

        return movies;
    }

}
