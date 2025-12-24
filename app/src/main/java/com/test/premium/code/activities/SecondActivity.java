package com.test.premium.code.activities;

import android.os.Bundle;
import android.support.v7.app.AppCompatActivity;
import com.test.premium.code.R;
import android.view.*;
import android.content.*;
import android.app.*;
import android.os.*;
import android.support.v4.app.*;
import android.media.*;
import android.support.design.widget.*;
import android.widget.*;
import android.net.*;

public class SecondActivity extends AppCompatActivity {
	
	VideoView video;
	
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.about_us);
		
		video = (VideoView) findViewById(R.id.video);
		Uri uri = Uri.parse("android.resource://" + getPackageName() + "/" + R.raw.meapp_intro);
		video.setVideoURI(uri);
		video.start();
		video.requestFocus();
		video.setOnPreparedListener(new MediaPlayer.OnPreparedListener() {

				@Override

				public void onPrepared(MediaPlayer mp) {

                     mp.setLooping(true);

				}

			});	
		
		
		if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            NotificationChannel channel = new NotificationChannel("n", "n", NotificationManager.IMPORTANCE_DEFAULT);
            NotificationManager manager = getSystemService(NotificationManager.class);
            manager.createNotificationChannel(channel);

            NotificationCompat.Builder builder = new NotificationCompat.Builder(this, "n")
				.setContentTitle("Premium Code")
				.setContentText("Donate please 🥺🥺🥺😁😅")
				.setSmallIcon(R.mipmap.ic_launcher)
				.setAutoCancel(false);
				

            NotificationManagerCompat managerCompat = NotificationManagerCompat.from(this);
			
			

            /**
             * -------- this is click event for notification to open application -----------
             */
			 

            PendingIntent contentIntent = PendingIntent.getActivity(this, 0,
																	new Intent(this, Donate.class), PendingIntent.FLAG_UPDATE_CURRENT);

            builder.setContentIntent(contentIntent);

            /**
             * ----------------------------------------------------------------------------------
             */

            managerCompat.notify(999, builder.build());
        }
		
    }
	
	public void intent(View view)
	{

		Intent i = new Intent(getApplicationContext(),MainActivity.class);
		startActivity(i);
		

	}
	
	
}