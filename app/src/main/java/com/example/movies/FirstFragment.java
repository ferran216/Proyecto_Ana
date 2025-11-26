package com.example.movies;

import android.content.Context;
import android.content.SharedPreferences;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.preference.PreferenceManager;
import androidx.recyclerview.widget.DividerItemDecoration;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.example.movies.databinding.FragmentFirstBinding;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class FirstFragment extends Fragment {

    private FragmentFirstBinding binding;
    private MoviesAdapter adapter;
    private List<Movie> items;

    public enum LoadingState {
        LOADING, SUCCESS, ERROR, EMPTY
    }

    public enum ErrorType {
        NO_INTERNET, NETWORK_ERROR, API_ERROR, JSON_ERROR, UNKNOWN_ERROR
    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        binding = FragmentFirstBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        // Datos de ejemplo mientras se carga la API
        setupRecyclerViewWithSampleData();

        // Cargar películas reales
        refresh();
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setHasOptionsMenu(true); // Activar menú superior
    }

    @Override
    public void onCreateOptionsMenu(Menu menu, MenuInflater inflater) {
        super.onCreateOptionsMenu(menu, inflater);
        inflater.inflate(R.menu.menu_pelis_fragment, menu);
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == R.id.action_refresh) {
            refresh();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
    private void refresh() {
        setLoadingState(LoadingState.LOADING, "Carregant pel·lícules...");

        ExecutorService executor = Executors.newSingleThreadExecutor();
        Handler handler = new Handler(Looper.getMainLooper());
        executor.execute(() -> {
            try {
                if (!isNetworkAvailable()) {
                    getActivity().runOnUiThread(() -> handleError(ErrorType.NO_INTERNET));
                    return;
                }

                SharedPreferences preferences = PreferenceManager.getDefaultSharedPreferences(getContext());                  // (1)
                String pais = preferences.getString("pais", "es");
                String tipusConsulta = preferences.getString("tipus_consulta", "vistes");

                MovieDBAPI api = new MovieDBAPI();
                ArrayList<Movie> result = null;
                if (tipusConsulta.equals("mesvistes")) {                                     // (4)
                    result = api.getPeliculesMesVistes(pais);                             // (5)
                } else {
                    result = api.getProximesEstrenes(pais);                               // (6)
                }

                ArrayList<Movie> finalResult = result;
                handler.post(() -> {
                    if (finalResult != null && !finalResult.isEmpty()) {
                        adapter.updateMovies(finalResult);
                        setLoadingState(LoadingState.SUCCESS, null);
                    } else {
                        setLoadingState(LoadingState.EMPTY, "No s'han trobat pel·lícules");
                    }
                });

            } catch (Exception e) {
                getActivity().runOnUiThread(() -> handleError(ErrorType.UNKNOWN_ERROR));
                Log.e("FirstFragment", "Error desconegut", e);
            }
        });
    }

    private void updateMoviesList(ArrayList<Movie> movies) {
        if (movies != null && !movies.isEmpty()) {
            if (adapter != null) {
                adapter.updateMovies(movies);
            } else {
                items = movies;
                setupRecyclerView();
            }
        } else {
            setLoadingState(LoadingState.EMPTY, "No s'han trobat pel·lícules");
        }
    }

    private void handleError(ErrorType errorType) {
        String message;
        String toastMessage;
        boolean showRetry = true;

        switch (errorType) {
            case NO_INTERNET:
                message = "No hi ha connexió a Internet.\nVerifica la teva connectivitat.";
                toastMessage = "Sense connexió a Internet";
                break;
            case NETWORK_ERROR:
                message = "Error de xarxa.\nIntenta-ho més tard.";
                toastMessage = "Error de connexió";
                break;
            case API_ERROR:
                message = "Servei no disponible.\nIntenta-ho més tard.";
                toastMessage = "Servei no disponible";
                break;
            case JSON_ERROR:
                message = "Error processant dades.\nIntenta actualitzar.";
                toastMessage = "Error processant dades";
                break;
            default:
                message = "Error inesperat.\nIntenta-ho més tard.";
                toastMessage = "Error inesperat";
                showRetry = false;
        }

        setLoadingState(LoadingState.ERROR, message);
        Toast.makeText(getContext(), toastMessage, Toast.LENGTH_SHORT).show();

        if (showRetry) {
            setupRetryButton();
        }
    }

    private void setupRetryButton() {
        binding.tvMessage.setOnClickListener(v -> {
            binding.tvMessage.setOnClickListener(null);
            refresh();
        });
        binding.tvMessage.append("\n\nToca per tornar a intentar");
        binding.tvMessage.setTextColor(
                ContextCompat.getColor(getContext(), android.R.color.holo_blue_dark)
        );
    }

    private void setupRecyclerView() {
        adapter = new MoviesAdapter(getContext(), items);
        binding.rvPelis.setLayoutManager(new LinearLayoutManager(getContext()));
        binding.rvPelis.setAdapter(adapter);
        DividerItemDecoration divider = new DividerItemDecoration(getContext(),
                DividerItemDecoration.VERTICAL);
        binding.rvPelis.addItemDecoration(divider);

        adapter.setOnMovieClickListener((movie, position) -> {
            Toast.makeText(getContext(), "Has seleccionat: " + movie.getTitle(),
                    Toast.LENGTH_SHORT).show();
        });
    }

    private void setupRecyclerViewWithSampleData() {
        // Dades d'exemple mentre carreguen les reals
        List<Movie> sampleMovies = Arrays.asList(
                new Movie("Carregant...", "...", "...","")
        );
        items = new ArrayList<>(sampleMovies);

        adapter = new MoviesAdapter(getContext(), items);
        binding.rvPelis.setLayoutManager(new LinearLayoutManager(getContext()));
        binding.rvPelis.setAdapter(adapter);
    }
    private void setLoadingState(LoadingState state, String message) {
        switch (state) {
            case LOADING:
                binding.progressBar.setVisibility(View.VISIBLE);
                binding.tvMessage.setVisibility(View.VISIBLE);
                binding.tvMessage.setText(message != null ? message : "Carregant...");
                binding.rvPelis.setVisibility(View.GONE);
                break;
            case SUCCESS:
                binding.progressBar.setVisibility(View.GONE);
                binding.tvMessage.setVisibility(View.GONE);
                binding.rvPelis.setVisibility(View.VISIBLE);
                break;
            case ERROR:
                binding.progressBar.setVisibility(View.GONE);
                binding.tvMessage.setVisibility(View.VISIBLE);
                binding.tvMessage.setText(message != null ? message : "Error carregant dades");
                if (adapter == null || adapter.getItemCount() == 0) {
                    binding.rvPelis.setVisibility(View.GONE);
                }
                break;
            case EMPTY:
                binding.progressBar.setVisibility(View.GONE);
                binding.tvMessage.setVisibility(View.VISIBLE);
                binding.tvMessage.setText(message != null ? message : "No s'han trobat pel·lícules");
                binding.rvPelis.setVisibility(View.GONE);
                break;
        }
    }
    private boolean isNetworkAvailable() {
        ConnectivityManager connectivityManager =
                (ConnectivityManager) getContext().getSystemService(Context.CONNECTIVITY_SERVICE);

        if (connectivityManager != null) {
            if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.M) {
                NetworkCapabilities capabilities =
                        connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork());
                return capabilities != null &&
                        capabilities.hasCapability(NetworkCapabilities.NET_CAPABILITY_INTERNET);
            } else {
                NetworkInfo activeNetwork = connectivityManager.getActiveNetworkInfo();
                return activeNetwork != null && activeNetwork.isConnectedOrConnecting();
            }
        }
        return false;

    }


    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
