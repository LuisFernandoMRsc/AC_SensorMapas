package com.example.ac_sensormapas;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
public class AccelerometerFragment extends Fragment implements SensorEventListener {
    private SensorManager sensorManager;
    private  Sensor acelerometro;
    private  TextView txtValorA, txtValorB, txtValorC;
    @Override
    public void onAttach(@NonNull Context context){
        super.onAttach(context);
        sensorManager=(SensorManager) context.getSystemService(context.SENSOR_SERVICE);
        if(sensorManager !=null){
            acelerometro =sensorManager.getDefaultSensor(Sensor.TYPE_ACCELEROMETER);
        }
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstance){
        View view =inflater.inflate(R.layout.fragment_accelerometer,container, false);
        txtValorA=view.findViewById(R.id.txtValorA);
        txtValorB=view.findViewById(R.id.txtValorB);
        txtValorC=view.findViewById(R.id.txtValorC);
        return view;
    }
    @Override
    public void onResume(){
        super.onResume();
        if (acelerometro != null) {
            sensorManager.registerListener(this,acelerometro,SensorManager.SENSOR_DELAY_UI);
        }
    }
    @Override
    public void onPause() {
        super.onPause();
        // Detener el sensor cuando el fragment no está visible
        sensorManager.unregisterListener(this);
    }
    public void onSensorChanged(SensorEvent event){
        float x=event.values[0];
        float y=event.values[1];
        float z=event.values[2  ];
        txtValorA.setText(String.format("X: %.2f", x));
        txtValorB.setText(String.format("Y: %.2f", y));
        txtValorC.setText(String.format("Z: %.2f", z));


    }
    @Override
    public void onAccuracyChanged(Sensor sensor, int accuracy) {

    }
}