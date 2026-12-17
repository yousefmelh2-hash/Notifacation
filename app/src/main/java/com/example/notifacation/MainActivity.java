package com.example.notifacation;

import android.Manifest;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
Button bAddTimeAlarm, bNow, bWhere, bSetAlarm;
TextView tvWhere;
EditText etTimeAfter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        initComponents();

        if (Build.VERSION.SDK_INT >= 33 && checkSelfPermission(Manifest.permission.POST_NOTIFICATIONS) != PackageManager.PERMISSION_GRANTED)
        { requestPermissions(new String[]{ Manifest.permission.POST_NOTIFICATIONS}, 100); }

        bNow.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                NotificationChannels.showNotification(getApplicationContext(),1);
            }
        });

    }

    private void initComponents() {
        bAddTimeAlarm=findViewById(R.id.bAddTimeAlarm);
        bNow=findViewById(R.id.bNow);
        bWhere=findViewById(R.id.bWhere);
        bSetAlarm=findViewById(R.id.bSetAlarm);
        tvWhere=findViewById(R.id.tvWhere);
        etTimeAfter=findViewById(R.id.etTimeAfter);
    }
}