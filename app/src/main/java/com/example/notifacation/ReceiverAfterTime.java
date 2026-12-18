package com.example.notifacation;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.widget.Toast;

public class ReceiverAfterTime extends BroadcastReceiver {

    @Override
    public void onReceive(Context context, Intent intent) {
        int id = 1;
        if (intent != null) {
            id = intent.getIntExtra("reminderId", 1);
        }
        NotificationChannels.showNotification(context, id);
        }
    }