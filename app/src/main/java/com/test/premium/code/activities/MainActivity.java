package com.test.premium.code.activities;

import android.os.Bundle;
import android.support.v7.app.AppCompatActivity;
import com.test.premium.code.R;
import android.support.v7.widget.PopupMenu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Toast;
import android.content.*;
import android.support.annotation.*;
import android.support.design.widget.*;
import android.app.*;
import android.os.*;
import android.support.v7.widget.*;
import android.support.v4.app.*;
import java.io.*;

public class MainActivity extends AppCompatActivity implements PopupMenu.OnMenuItemClickListener {
	public static final String NOTIFICATION_CHANNEL_ID = "10001" ;
	private final static String default_notification_channel_id = "default" ;
	
	
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
		
		StringBuffer stringBuffer = new StringBuffer();
		try {
			//Attaching BufferedReader to the FileInputStream by the help of InputStreamReader
			BufferedReader inputReader = new BufferedReader(new InputStreamReader(
																MainActivity.this.openFileInput("Goal")));
			String inputString;
			//Reading data line by line and storing it into the stringbuffer
			while ((inputString = inputReader.readLine()) != null) {
				stringBuffer.append(inputString + "\n");
			}

		} catch (IOException e) {
			e.printStackTrace();

			Intent i = new Intent(getApplicationContext(),GoalActivity.class);
			startActivity(i);


		}
		
		NotificationManager NotificationManager = (NotificationManager) getSystemService( NOTIFICATION_SERVICE ) ;
		NotificationCompat.Builder Builder = new NotificationCompat.Builder(MainActivity. this, default_notification_channel_id ) ;
		Builder.setContentTitle( "Your Goal" ) ;
		Builder.setStyle(new NotificationCompat.BigTextStyle()
						  .bigText("Greetings and Thanks for downloading MeApp. Have a nice day but remember this is your goal : " + stringBuffer.toString() + "." + "But don't forget to rate MeApp."));
		Builder.setContentText( "Goal" ) ;
		Builder.setTicker( "Your Goal" ) ;
		Builder.setSmallIcon(R.mipmap.ic_launcher) ;
		Builder.setAutoCancel( true ) ;
		if (android.os.Build.VERSION. SDK_INT >= android.os.Build.VERSION_CODES. O ) {
			int importance = NotificationManager. IMPORTANCE_HIGH ;
			NotificationChannel notificationChannel = new NotificationChannel( NOTIFICATION_CHANNEL_ID , "NOTIFICATION_CHANNEL_NAME" , importance) ;
			Builder.setChannelId( NOTIFICATION_CHANNEL_ID ) ;
			assert NotificationManager != null;
			NotificationManager.createNotificationChannel(notificationChannel) ;
		}
		PendingIntent Intent = PendingIntent.getActivity(this, 0,												new Intent(this, Goal.class), PendingIntent.FLAG_UPDATE_CURRENT);
		Builder.setContentIntent(Intent);
		assert NotificationManager != null;
		NotificationManager.notify(( int ) System. currentTimeMillis () , Builder.build()) ;
		
	
		
		Toolbar toolbar = (Toolbar) findViewById(R.id.toolbar);
		toolbar.inflateMenu(R.menu.menu_main);

        toolbar.setNavigationOnClickListener(new View.OnClickListener() {

				@Override

				public void onClick(View view) {

					MainActivity.this.finish();
					System.exit(0);
					
				}

		});
		

        toolbar.setOnMenuItemClickListener(new Toolbar.OnMenuItemClickListener() {

				@Override

				public boolean onMenuItemClick(MenuItem item) {

					switch (item.getItemId()){

						case R.id.item1:

							Intent d = new Intent(getApplicationContext(),Donate.class);
							startActivity(d);

							return true;
						case R.id.item2:

							Intent h = new Intent(getApplicationContext(),SecondActivity.class);
							startActivity(h);

							return true;

						case R.id.item3:

							Toast.makeText(getApplicationContext(),"Still under development, courtesy of Premium code",Toast.LENGTH_SHORT).show();
							
							Intent s = new Intent(getApplicationContext(),ToolsActivity.class);
							startActivity(s);

							return true;

						case R.id.item4:

							Toast.makeText(getApplicationContext(),"Still under development, courtesy of Premium code",Toast.LENGTH_SHORT).show();
							
							Intent i = new Intent(getApplicationContext(),SearchActivity.class);
							startActivity(i);

							return true;

						case R.id.item5:

							Toast.makeText(getApplicationContext(),"Thanks for downloading MeApp",Toast.LENGTH_SHORT).show();

							return true;
							
						case R.id.item6:

							Toast.makeText(getApplicationContext(),"Still under development, courtesy of Premium code",Toast.LENGTH_SHORT).show();

							Intent p = new Intent(getApplicationContext(),Speech.class);
							startActivity(p);

							return true;
							
						case R.id.item7:

							Toast.makeText(getApplicationContext(),"Still under development, courtesy of Premium code",Toast.LENGTH_SHORT).show();

							Intent c = new Intent(getApplicationContext(),CalculateActivity.class);
							startActivity(c);

							return true;
						case R.id.item8:

							Toast.makeText(getApplicationContext(),"Still under development, courtesy of Premium code",Toast.LENGTH_SHORT).show();

							Intent so = new Intent(getApplicationContext(),SongActivity.class);
							startActivity(so);

							return true;
							
						
					}

					return true;

				}



			});


		
		final ProgressDialog progressDialog = new ProgressDialog(MainActivity.this);
        progressDialog.setMax(100);
        progressDialog.setTitle("Okoh Micah-Premium code");
        progressDialog.setMessage("Loading...");
        progressDialog.setProgressStyle(ProgressDialog.STYLE_HORIZONTAL);
		progressDialog.setCanceledOnTouchOutside(false);
        progressDialog.show();

        final Handler handler = new Handler(){
            @Override
            public void handleMessage(@NonNull Message msg) {
                super.handleMessage(msg);
                progressDialog.incrementProgressBy(5);
            }
        };

        new Thread(new Runnable() {
				@Override
				public void run() {
					try {
						while (progressDialog.getProgress() <= progressDialog
							   .getMax()) {
							Thread.sleep(200);
							handler.sendMessage(handler.obtainMessage());
							if (progressDialog.getProgress() == progressDialog
                                .getMax()) {
								progressDialog.dismiss();
								
								
								
							}
						}
					} catch (Exception e) {
						e.printStackTrace();
					}
				}
			}).start();
		
		
		
	
	}
		
		
	
	public void btShowPopupMenu(View view) {
		PopupMenu popup = new PopupMenu(this, view);
		popup.setOnMenuItemClickListener(this);
		popup.inflate(R.menu.popup_menu_main);
		popup.show();
	}

	@Override
	public boolean onMenuItemClick(MenuItem menuItem) {
		switch (menuItem.getItemId()) {
			case R.id.menu_aboutus:
			showToast("Okoh Micah-Premium code");
				break;
			case R.id.menu_help:
				showToast("still under development");
				break;
		}
		return false;
	}

	private void showToast(String str) {
		Toast.makeText(getApplicationContext(), str, Toast.LENGTH_SHORT).show();
	}
	
	public void intent(View view)
	{
		
		Intent i = new Intent(getApplicationContext(),SecondActivity.class);
		startActivity(i);
		
		Snackbar snackbar = Snackbar
			.make(view, "Thanks for downloading", Snackbar.LENGTH_LONG)
			.setAction("Donate", new View.OnClickListener() {
				@Override
				public void onClick(View v) {


					Intent i = new Intent(getApplicationContext(),Donate.class);
					startActivity(i);

				}
			});
		snackbar.show();
		
		
		
	}
	
	public void online(View view)
	{

		Intent i = new Intent(getApplicationContext(),OnlineActivity.class);
		startActivity(i);
		
		
		Snackbar snackbar = Snackbar
			.make(view, "Thanks for downloading", Snackbar.LENGTH_LONG)
			.setAction("Donate", new View.OnClickListener() {
				@Override
				public void onClick(View v) {


					Intent i = new Intent(getApplicationContext(),Donate.class);
					startActivity(i);

				}
			});
		snackbar.show();

	}
	
	public void videos(View view)
	{

		Intent i = new Intent(getApplicationContext(),VideoActivity.class);
		startActivity(i);
		
		
		Snackbar snackbar = Snackbar
			.make(view, "Thanks for downloading", Snackbar.LENGTH_LONG)
			.setAction("Donate", new View.OnClickListener() {
				@Override
				public void onClick(View v) {


					Intent i = new Intent(getApplicationContext(),Donate.class);
					startActivity(i);

				}
			});
		snackbar.show();

	}
	
	
	public void news(View view)
	{

		Intent i = new Intent(getApplicationContext(),NewsActivity.class);
		startActivity(i);
		
		Snackbar snackbar = Snackbar
			.make(view, "Thanks for downloading", Snackbar.LENGTH_LONG)
			.setAction("Donate", new View.OnClickListener() {
				@Override
				public void onClick(View v) {


					Intent i = new Intent(getApplicationContext(),Donate.class);
					startActivity(i);

				}
			});
		snackbar.show();

	}
	
	public void fashion(View view)
	{

		Intent i = new Intent(getApplicationContext(),FashionActivity.class);
		startActivity(i);
		
		Snackbar snackbar = Snackbar
			.make(view, "Thanks for downloading", Snackbar.LENGTH_LONG)
			.setAction("Donate", new View.OnClickListener() {
				@Override
				public void onClick(View v) {


					Intent i = new Intent(getApplicationContext(),Donate.class);
					startActivity(i);

				}
			});
		snackbar.show();

	}
	
	
	public void music(View view)
	{

		Intent i = new Intent(getApplicationContext(),MusicActivity.class);
		startActivity(i);
		
		Snackbar snackbar = Snackbar
			.make(view, "Thanks for downloading", Snackbar.LENGTH_LONG)
			.setAction("Donate", new View.OnClickListener() {
				@Override
				public void onClick(View v) {


					Intent i = new Intent(getApplicationContext(),Donate.class);
					startActivity(i);

				}
			});
		snackbar.show();

	}
	
	public void search(View view)
	{

		Intent i = new Intent(getApplicationContext(),SearchActivity.class);
		startActivity(i);
		
		Snackbar snackbar = Snackbar
			.make(view, "Thanks for downloading", Snackbar.LENGTH_LONG)
			.setAction("Donate", new View.OnClickListener() {
				@Override
				public void onClick(View v) {


					Intent i = new Intent(getApplicationContext(),Donate.class);
					startActivity(i);

				}
			});
		snackbar.show();

	}
	
	public void game(View view)
	{

		Intent i = new Intent(getApplicationContext(),GameActivity.class);
		startActivity(i);
		
		
		Snackbar snackbar = Snackbar
			.make(view, "Thanks for downloading", Snackbar.LENGTH_LONG)
			.setAction("Donate", new View.OnClickListener() {
				@Override
				public void onClick(View v) {


					Intent i = new Intent(getApplicationContext(),Donate.class);
					startActivity(i);

				}
			});
		snackbar.show();
	}
	
	public void shopping(View view)
	{

		Intent i = new Intent(getApplicationContext(),ShoppingActivity.class);
		startActivity(i);
		
		Snackbar snackbar = Snackbar
			.make(view, "Thanks for downloading", Snackbar.LENGTH_LONG)
			.setAction("Donate", new View.OnClickListener() {
				@Override
				public void onClick(View v) {


					Intent i = new Intent(getApplicationContext(),Donate.class);
					startActivity(i);

				}
			});
		snackbar.show();

	}
	
	public void dev(View view)
	{

		Toast.makeText(getApplicationContext(),"Still under development, courtesy of Premium code",Toast.LENGTH_SHORT).show();
	

	}
	
	public void map(View view)
	{
		
		AlertDialog alertDialog = new AlertDialog.Builder(MainActivity.this).create();
		alertDialog.setTitle("Premium Code");
		alertDialog.setMessage("To use the map and notes function you will have to download two of our apps, they are small sized and will not waste time thank you. If you have downloaded the apps ignore this message,Courtesy of : Okoh Micah-Premum code");
		alertDialog.setButton(AlertDialog.BUTTON_NEUTRAL, "Got It", new DialogInterface.OnClickListener() {
				@Override
				public void onClick(DialogInterface dialog, int which) {
					Toast.makeText(getApplicationContext(),"This app is still under development, courtesy of Premium code",Toast.LENGTH_SHORT).show();
					dialog.dismiss();
				}
			});
		alertDialog.show();
		
		Toast.makeText(getApplicationContext(),"Still under development, courtesy of Premium code",Toast.LENGTH_SHORT).show();
		
		Snackbar snackbar = Snackbar
			.make(view, "Thanks for downloading", Snackbar.LENGTH_LONG)
			.setAction("Donate", new View.OnClickListener() {
				@Override
				public void onClick(View v) {


					Intent i = new Intent(getApplicationContext(),Donate.class);
					startActivity(i);

				}
			});
		snackbar.show();
		
	}
	
	
	public void notes(View view)
	{
		
		Intent i = new Intent(getApplicationContext(),TodolistActivity.class);
		startActivity(i);
		
		Snackbar snackbar = Snackbar
			.make(view, "Thanks for downloading", Snackbar.LENGTH_LONG)
			.setAction("Donate", new View.OnClickListener() {
				@Override
				public void onClick(View v) {


					Intent i = new Intent(getApplicationContext(),Donate.class);
					startActivity(i);

				}
			});
		snackbar.show();
		
	}
	
	
	public void exit(View view)
	{
		
		MainActivity.this.finish();
		System.exit(0);
		
	}
	
	public void account(View view)
	{

		Intent i = new Intent(getApplicationContext(),ToolsActivity.class);
		startActivity(i);
		
	}

	
}
