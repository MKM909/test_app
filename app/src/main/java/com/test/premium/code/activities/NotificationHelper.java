package com.test.premium.code.activities;
import android.app.*;
import android.content.*;
import android.os.*;
import android.support.v4.app.*;
import android.annotation.*;
import android.support.v7.gridlayout.*;

public class NotificationHelper extends ContextWrapper {

    public static final String channelID = "channelID";
    public static final String channelName = "Channel Name";
    private NotificationManager mManager;

    public NotificationHelper(Context base) {
        super(base);
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            createChannel();
        }
    }

    @TargetApi(Build.VERSION_CODES.O)
    private void createChannel() {
        NotificationChannel channel = new NotificationChannel(channelID, channelName, NotificationManager.IMPORTANCE_HIGH);
        getManager().createNotificationChannel(channel);
    }

    public NotificationManager getManager() {
        if (mManager == null) {
            mManager = (NotificationManager) getSystemService(Context.NOTIFICATION_SERVICE);
        }
        return mManager;
    }

    public NotificationCompat.Builder getChannelNotification(String title, String description) {
        return new NotificationCompat.Builder(getApplicationContext(), channelID)
			.setContentTitle(title)
			.setContentText(description)
			.setSmallIcon(R.mipmap.ic_launcher);
    }
}