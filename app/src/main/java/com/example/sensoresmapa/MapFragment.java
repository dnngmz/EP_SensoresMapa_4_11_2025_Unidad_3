package com.example.sensoresmapa;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.gms.maps.SupportMapFragment;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.MarkerOptions;

public class MapFragment extends Fragment implements OnMapReadyCallback {
    private GoogleMap myMap;
    MarkerOptions options = new MarkerOptions();

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_map, container, false);

        SupportMapFragment mapFragment = (SupportMapFragment)  getChildFragmentManager().findFragmentById(R.id.map);
        mapFragment.getMapAsync(this);

        return view;
    }
    @Override
    public void onMapReady(@NonNull GoogleMap googleMap) {
        myMap = googleMap;
        LatLng santaCruz = new LatLng(-17.78629, -63.18117);
        myMap.moveCamera(CameraUpdateFactory.newLatLng(santaCruz));
        options.position(santaCruz).title("Santa Cruz");
        options.icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_BLUE));
        myMap.addMarker(options);
    }

    public void changeMarkerAppearance(double magnitudAccel, double magnitudGyroscope) {
        if (myMap != null && options != null) {
            if (magnitudAccel >= -2 && magnitudAccel <= 2)
            {
                options.icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_GREEN));
                options.title("Movimiento suave acelerómetro detectado");
            } else if (magnitudAccel >= 2 && magnitudAccel <= 5) {
                options.icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_YELLOW));
                options.title("Movimiento moderado acelerómetro detectado");
            } else if (magnitudAccel > 5) {
                options.icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_RED));
                options.title("Movimiento brusco acelerómetro detectado");
            }
        }

        if (myMap != null && options != null) {
            if (magnitudGyroscope >= -2 && magnitudGyroscope <= 2)
            {
                options.icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_GREEN));
                options.title("Movimiento suave giroscopio detectado");
            } else if (magnitudAccel >= -5 && magnitudAccel <= -2) {
                options.icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_YELLOW));
                options.title("Movimiento moderado giroscopio detectado");
            } else if (magnitudAccel <= -5) {
                options.icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_RED));
                options.title("Movimiento brusco giroscopio detectado");
            }

        }
    }
}