package com.example.sensoresmapa;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.gms.maps.MapFragment;

public class MainActivity extends AppCompatActivity implements SensorFragment.OnMovementListener {

    private MapFragment mapFragment;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        mapFragment = (MapFragment) getSupportFragmentManager()
                .findFragmentById(R.id.MapFragment);
    }

    @Override
    public void onDeviceMoved(double magnitudAccel, double magnitudGyroscope) {
        if (mapFragment != null) {
            mapFragment.changeMarkerAppearance(magnitudAccel, magnitudGyroscope);
        }
    }
}