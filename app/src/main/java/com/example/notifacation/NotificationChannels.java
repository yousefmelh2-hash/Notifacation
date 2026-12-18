package com.example.notifacation;

import android.Manifest;
import android.app.Application;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Build;

import androidx.core.app.NotificationCompat;

public class NotificationChannels extends Application { // it also runs in the background alongside onCreate in the MainActivity
    public static final String CHANNEL_1_ID = "reminders";

    @Override
    public void onCreate() {
        super.onCreate();
        NotificationChannel channel = new NotificationChannel( CHANNEL_1_ID, "Reminders", NotificationManager.IMPORTANCE_HIGH);
        NotificationManager manager = getSystemService(NotificationManager.class);
        manager.createNotificationChannel(channel);


    }


    public static void showNotification (Context context, int id) {
        if (Build.VERSION.SDK_INT >= 33 &&
                context.checkSelfPermission(Manifest.permission.POST_NOTIFICATIONS)
                        != PackageManager.PERMISSION_GRANTED) {
            return;
         }
        Intent intent = new Intent(context, MainActivity.class);
        PendingIntent open = PendingIntent.getActivity(context, id, intent, PendingIntent.FLAG_IMMUTABLE);

            Notification notification = new NotificationCompat.Builder(context, CHANNEL_1_ID)
                    .setSmallIcon(R.drawable.my_notif_icon)
                    .setContentTitle("الو")
                    .setContentText("hi its me")
                    .setContentIntent(open)
                    .setAutoCancel(true)
                    .build();
            NotificationManager manager =
                    context.getSystemService(NotificationManager.class);
            manager.notify(id, notification);
        }
    }
