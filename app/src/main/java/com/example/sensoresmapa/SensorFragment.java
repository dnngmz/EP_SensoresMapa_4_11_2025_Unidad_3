package com.example.sensoresmapa;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;

import java.util.ArrayList;

public class SensorFragment extends Fragment implements SensorEventListener {
    ArrayList<Double> listaMovimientos = new ArrayList<>();
    double magnitudAccel;
    double magnitudGyroscope;
    private TextView xCoor, yCoor, zCoor;
    private TextView xCoor2, yCoor2, zCoor2;
    private SensorManager sensorManager;
    private Sensor acelerometro;
    private Sensor giroscopio;
    public interface OnMovementListener {
        void onDeviceMoved(double magnitudAccel, double magnitudGyroscope);
    }

    private OnMovementListener movementListener;

    @Override
    public void onAttach(Context context) {
        super.onAttach(context);
        if (context instanceof OnMovementListener) {
            movementListener = (OnMovementListener) context;
        }
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_sensor, container, false);

        xCoor = view.findViewById(R.id.xcoor);
        yCoor = view.findViewById(R.id.ycoor);
        zCoor = view.findViewById(R.id.zcoor);

        xCoor2 = view.findViewById(R.id.xcoor2);
        yCoor2 = view.findViewById(R.id.ycoor2);
        zCoor2 = view.findViewById(R.id.zcoor2);

        sensorManager = (SensorManager) requireActivity().getSystemService(Context.SENSOR_SERVICE);
        acelerometro = sensorManager.getDefaultSensor(Sensor.TYPE_ACCELEROMETER);
        giroscopio = sensorManager.getDefaultSensor(Sensor.TYPE_GYROSCOPE);

        if (acelerometro == null) {
            Toast.makeText(requireContext(), "Tu dispositivo no tiene acelerómetro", Toast.LENGTH_LONG).show();
        }

        if (acelerometro == null) {
            Toast.makeText(requireContext(), "Tu dispositivo no tiene giroscopio", Toast.LENGTH_LONG).show();
        }

        return view;
    }

    @Override
    public void onResume() {
        super.onResume();
        if (acelerometro != null)
            sensorManager.registerListener(this, acelerometro, SensorManager.SENSOR_DELAY_NORMAL);
        if (giroscopio != null)
            sensorManager.registerListener(this, giroscopio, SensorManager.SENSOR_DELAY_NORMAL);
    }

    @Override
    public void onPause() {
        super.onPause();
        sensorManager.unregisterListener(this);
    }

    @Override
    public void onSensorChanged(SensorEvent event) {
        if (event.sensor.getType() == Sensor.TYPE_ACCELEROMETER) {
            float x = event.values[0];
            float y = event.values[1];
            float z = event.values[2];

            xCoor.setText(String.format("%.2f", x));
            yCoor.setText(String.format("%.2f", y));
            zCoor.setText(String.format("%.2f", z));

            double magnitud = Math.sqrt(x * x + y * y + z * z);
            listaMovimientos.add(magnitud);
            for (int i = 0; i < 3; i++) {

            }
            magnitudAccel = magnitud;
        } else {
            float x = event.values[0];
            float y = event.values[1];
            float z = event.values[2];

            xCoor.setText(String.format("%.2f", x));
            yCoor.setText(String.format("%.2f", y));
            zCoor.setText(String.format("%.2f", z));

            double magnitud = Math.sqrt(x * x + y * y + z * z);
            magnitudGyroscope = magnitud;
        }
    }

    @Override
    public void onAccuracyChanged(Sensor sensor, int accuracy) {

    }
}