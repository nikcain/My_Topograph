package net.nikcain.mytopograph.ui.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;
import android.Manifest;
import android.content.pm.PackageManager;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;

import androidx.appcompat.app.AlertDialog;
import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationServices;
import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.MapView;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.MarkerOptions;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import com.google.android.material.textfield.TextInputEditText;

import net.nikcain.mytopograph.R;
import net.nikcain.mytopograph.data.AppDatabase;
import net.nikcain.mytopograph.data.LocationItem;
import net.nikcain.mytopograph.databinding.FragmentLocationListBinding;
import net.nikcain.mytopograph.ui.adapter.LocationListAdapter;

import java.util.concurrent.Executors;

public class LocationListFragment extends Fragment {

    private FragmentLocationListBinding binding;
    private LocationListAdapter adapter;
    private AppDatabase database;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentLocationListBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        
        database = AppDatabase.getDatabase(requireContext());
        setupRecyclerView();
        
        ViewCompat.setOnApplyWindowInsetsListener(binding.getRoot(), (v, windowInsets) -> {
            Insets insets = windowInsets.getInsets(WindowInsetsCompat.Type.systemBars());
            binding.recyclerView.setPadding(0, insets.top, 0, 0);
            return windowInsets;
        });

        binding.fabAddLocation.setOnClickListener(v -> showAddLocationDialog());
        
        database.locationDao().getAllLocations().observe(getViewLifecycleOwner(), locations -> {
            adapter.submitList(locations);
        });
    }

    private void setupRecyclerView() {
        adapter = new LocationListAdapter(new LocationListAdapter.OnLocationClickListener() {
            @Override
            public void onToggleSelected(LocationItem location, boolean isSelected) {
                location.isSelected = isSelected;
                Executors.newSingleThreadExecutor().execute(() -> {
                    database.locationDao().update(location);
                });
            }

            @Override
            public void onDeleteClick(LocationItem location) {
                new MaterialAlertDialogBuilder(requireContext())
                        .setTitle("Delete Location")
                        .setMessage("Are you sure you want to delete " + location.name + "?")
                        .setPositiveButton("Delete", (dialog, which) -> {
                            Executors.newSingleThreadExecutor().execute(() -> {
                                database.locationDao().delete(location);
                            });
                        })
                        .setNegativeButton("Cancel", null)
                        .show();
            }
        });
        binding.recyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));
        binding.recyclerView.setAdapter(adapter);
    }

    private void showAddLocationDialog() {
        View dialogView = LayoutInflater.from(requireContext()).inflate(R.layout.dialog_add_location, null);
        TextInputEditText editName = dialogView.findViewById(R.id.edit_name);
        TextInputEditText editLat = dialogView.findViewById(R.id.edit_latitude);
        TextInputEditText editLon = dialogView.findViewById(R.id.edit_longitude);
        MaterialButton buttonPickMap = dialogView.findViewById(R.id.button_pick_map);

        buttonPickMap.setOnClickListener(v -> showMapPickerDialog(editLat, editLon));

        new MaterialAlertDialogBuilder(requireContext())
                .setTitle("Add New Location")
                .setView(dialogView)
                .setPositiveButton("Add", (dialog, which) -> {
                    String name = editName.getText().toString();
                    String latStr = editLat.getText().toString();
                    String lonStr = editLon.getText().toString();

                    if (name.isEmpty() || latStr.isEmpty() || lonStr.isEmpty()) {
                        Toast.makeText(requireContext(), "Please fill all fields", Toast.LENGTH_SHORT).show();
                        return;
                    }

                    try {
                        double lat = Double.parseDouble(latStr);
                        double lon = Double.parseDouble(lonStr);
                        
                        LocationItem newItem = new LocationItem(name, lat, lon, true);
                        Executors.newSingleThreadExecutor().execute(() -> {
                            database.locationDao().insert(newItem);
                        });
                    } catch (NumberFormatException e) {
                        Toast.makeText(requireContext(), "Invalid coordinates", Toast.LENGTH_SHORT).show();
                    }
                })
                .setNegativeButton("Cancel", null)
                .show();
    }

    private void showMapPickerDialog(TextInputEditText editLat, TextInputEditText editLon) {
        View pickerLayout = LayoutInflater.from(requireContext()).inflate(R.layout.dialog_map_picker, null);
        MapView mapView = pickerLayout.findViewById(R.id.picker_map_view);
        MaterialButton confirmButton = pickerLayout.findViewById(R.id.button_confirm_location);

        mapView.onCreate(null);
        mapView.onResume();

        final LatLng[] selectedPoint = {null};

        AlertDialog dialog = new MaterialAlertDialogBuilder(requireContext())
                .setView(pickerLayout)
                .setCancelable(true)
                .create();

        mapView.getMapAsync(googleMap -> {
            // Try to center on current location
            if (ContextCompat.checkSelfPermission(requireContext(), Manifest.permission.ACCESS_FINE_LOCATION) == PackageManager.PERMISSION_GRANTED) {
                googleMap.setMyLocationEnabled(true);
                FusedLocationProviderClient fusedLocationClient = LocationServices.getFusedLocationProviderClient(requireActivity());
                fusedLocationClient.getLastLocation().addOnSuccessListener(location -> {
                    if (location != null) {
                        googleMap.moveCamera(CameraUpdateFactory.newLatLngZoom(new LatLng(location.getLatitude(), location.getLongitude()), 15f));
                    }
                });
            }

            googleMap.setOnMapClickListener(latLng -> {
                googleMap.clear();
                googleMap.addMarker(new MarkerOptions().position(latLng));
                selectedPoint[0] = latLng;
                confirmButton.setVisibility(View.VISIBLE);
            });
        });

        confirmButton.setOnClickListener(v -> {
            if (selectedPoint[0] != null) {
                editLat.setText(String.valueOf(selectedPoint[0].latitude));
                editLon.setText(String.valueOf(selectedPoint[0].longitude));
                dialog.dismiss();
            }
        });

        dialog.show();
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
