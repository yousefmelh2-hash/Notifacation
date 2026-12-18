package com.example.notifacation;

import android.Manifest;
import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.provider.Settings;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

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

        bAddTimeAlarm.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String text = etTimeAfter.getText().toString().trim();
                try {
                    int seconds = Integer.parseInt(text);
                    if (seconds <= 0) {
                        Toast.makeText(MainActivity.this, "Invalid time", Toast.LENGTH_SHORT).show();
                        return;
                    }
                    long when = System.currentTimeMillis() + seconds * 1000L;
                    scheduleAlarm(when);

                }

                catch (NumberFormatException e) {
                    Toast.makeText(MainActivity.this, "Invalid time", Toast.LENGTH_SHORT).show();
                }

            }
        });

    }
    private int nextReminderId() {
        SharedPreferences prefs = getSharedPreferences("reminders", MODE_PRIVATE);
        int id = prefs.getInt("nextId", 2);
        if (id == Integer.MAX_VALUE) return -1;
        if (!prefs.edit().putInt("nextId", id + 1).commit())
        { return -1; } return id;
    }
    private void scheduleAlarm(long when) {
        AlarmManager manager = getSystemService(AlarmManager.class);
        if (Build.VERSION.SDK_INT >= 31 && !manager.canScheduleExactAlarms()) {
            Intent settings = new Intent(Settings.ACTION_REQUEST_SCHEDULE_EXACT_ALARM, Uri.parse("package:" + getPackageName())); // goes to settings and then there we allow the permission
            startActivity(settings);
            Toast.makeText(this, "Allow alarms, then try again",Toast.LENGTH_LONG).show();
            return;
        }
        int id = nextReminderId();
        if (id == -1) {        Toast.makeText(this, "Could not save ID",Toast.LENGTH_SHORT).show();
            return; }
        Intent intent = new Intent(this, ReceiverAfterTime.class);
        intent.putExtra("reminderId", id);
        PendingIntent pending = PendingIntent.getBroadcast(this,id, intent, PendingIntent.FLAG_IMMUTABLE);
        manager.setExactAndAllowWhileIdle(AlarmManager.RTC_WAKEUP, when, pending);
        Toast.makeText(this, "Scheduled #" + id,Toast.LENGTH_SHORT).show();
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