package com.example.testing;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;

import java.net.URL;

public class DownloadService extends Service {
    @Override
    public int onStartCommand(Intent intent, int flags, int startId) {
        new Thread(() -> {
            try{
                Thread.sleep(3000);
            } catch (Exception e) {
                e.printStackTrace();
            }
            Intent i = new Intent("DOWNLOAD_COMPLETE");
            i.setPackage(getPackageName());
            i.putExtra("status", "download complete");
            sendBroadcast(i);
            stopSelf();
        }).start();
        return START_NOT_STICKY;
    }

    @Override
    public IBinder onBind(Intent intent) {
        // TODO: Return the communication channel to the service.
        throw new UnsupportedOperationException("Not yet implemented");
    }
}