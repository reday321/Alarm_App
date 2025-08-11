package com.example.alarmclock;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.media.Ringtone;
import android.media.RingtoneManager;
import android.net.Uri;
import android.os.Handler;
import android.widget.Toast;

public class Alarm extends BroadcastReceiver {

    @Override
    public void onReceive(Context context, Intent intent) {
        Toast.makeText(context, "Reday Uthek Ghum theky ekhon", Toast.LENGTH_LONG).show();

        Uri alarmUri = Uri.parse("android.resource://" + context.getPackageName() + "/" + R.raw.alarm);
        Ringtone ringtone = RingtoneManager.getRingtone(context, alarmUri);
        ringtone.play();

        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                if (ringtone.isPlaying()) {
                    ringtone.stop();
                }
            }
        }, 5000);
    }
}