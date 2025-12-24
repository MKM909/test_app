package com.test.premium.code.activities;

import android.os.Bundle;
import android.support.v7.app.AppCompatActivity;
import com.test.premium.code.R;
import android.view.*;
import android.content.*;
import android.net.*;
import android.support.v7.widget.*;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import android.widget.ImageView;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.text.*;
import android.bluetooth.*;
import java.io.*;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.Toast;
import java.util.concurrent.TimeUnit;
import android.content.pm.*;
import android.telephony.*;
import android.support.design.widget.*;
import android.media.*;
import android.os.*;
import android.support.annotation.*;




public class TodolistActivity extends AppCompatActivity implements PopupMenu.OnMenuItemClickListener
{
	
	ImageView send;
	EditText message;
	CardView sender;
	CardView receiver;
	TextView sender_message;
	TextView receiver_message;
	Animation animation;
	String mess;
	String id;
	String id2;

	String ModelNumber, Board, Brand, Display, FingerPrint, ID, TAGS, Type, 
	AndroidVersion, APILevel, CodeName, INCREMENTAL;
	
	TelephonyManager tel;
	
	
	private Button b1,b2,b3,b4;
    private ImageView iv;
    private MediaPlayer mediaPlayer;

    private double startTime = 0;
    private double finalTime = 0;

    private Handler myHandler = new Handler();;
    private int forwardTime = 5000;
    private int backwardTime = 5000;
    private SeekBar seekbar;
    private TextView tx1,tx2,tx3;

    public static int oneTimeOnly = 0;
	private BottomSheetBehavior bottomSheetBehavior;
	
	
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_chat);
		
		StringBuffer NameBuffer = new StringBuffer();
		try {
			//Attaching BufferedReader to the FileInputStream by the help of InputStreamReader
			BufferedReader inputReader = new BufferedReader(new InputStreamReader(
																TodolistActivity.this.openFileInput("Name")));
			String inputString;
			//Reading data line by line and storing it into the stringbuffer
			while ((inputString = inputReader.readLine()) != null) {
				NameBuffer.append(inputString + "\n");
			}

		} catch (IOException e) {
			e.printStackTrace();
		}
		final String Name = NameBuffer.toString();
		
		StringBuffer AddressBuffer = new StringBuffer();
		try {
			//Attaching BufferedReader to the FileInputStream by the help of InputStreamReader
			BufferedReader inputReader = new BufferedReader(new InputStreamReader(
																TodolistActivity.this.openFileInput("Address")));
			String inputString;
			//Reading data line by line and storing it into the stringbuffer
			while ((inputString = inputReader.readLine()) != null) {
				AddressBuffer.append(inputString + "\n");
			}

		} catch (IOException e) {
			e.printStackTrace();
		}
		final String Address = AddressBuffer.toString();
		
		send = findViewById(R.id.send);
		message = findViewById(R.id.message);
		sender = findViewById(R.id.sender);
		receiver = findViewById(R.id.receiver);
		sender_message = findViewById(R.id.sender_message);
		receiver_message = findViewById(R.id.receiver_message);
		tel = (TelephonyManager) getSystemService(Context.TELEPHONY_SERVICE);
		
		ModelNumber = android.os.Build.MODEL;
        Board = android.os.Build.BOARD;
        Brand = android.os.Build.BRAND;
        Display = android.os.Build.DISPLAY;
        FingerPrint = android.os.Build.FINGERPRINT;
        ID = android.os.Build.ID;
        TAGS = android.os.Build.TAGS;
        Type = android.os.Build.TYPE;

        AndroidVersion = android.os.Build.VERSION.RELEASE;
        APILevel = android.os.Build.VERSION.SDK;
        CodeName = android.os.Build.VERSION.CODENAME;
        INCREMENTAL = android.os.Build.VERSION.INCREMENTAL;

		final BluetoothAdapter bAdapter = BluetoothAdapter.getDefaultAdapter();
		send.setOnClickListener(new View.OnClickListener() {  
				@Override  
				public void onClick(View view) {  
				
				    sender.setVisibility(View.VISIBLE);
					receiver.setVisibility(View.VISIBLE);
					mess = message.getText().toString();
					sender_message.setText(mess);
					
					switch (mess)
					{
						
						case "My Device info":
							receiver_message.setText(Html.fromHtml("Phone Type" +
																   "<br/><br/><font color = 'red';>Model Number : </font></font>" + ModelNumber 
																   + "<br/><font color = 'red';>Board : </font>" + Board
																   + "<br/><font color = 'red';>Brand : </font>" + Brand
																   + "<br/><font color = 'red';>Display : </font>" + Display
																   + "<br/><font color = 'red';>FingerPrint : </font>" + FingerPrint
																   + "<br/><font color = 'red';>ID : </font>" + ID
																   + "<br/><font color = 'red';>TAGS : </font>" + TAGS
																   + "<br/><font color = 'red';>Type : </font>" + Type        		

																   + "<br/>"

																   + "<br/><font color = 'red';>Android Version : </font>" + AndroidVersion
																   + "<br/><font color = 'red';>API Level : </font>" + APILevel
																   + "<br/><font color = 'red';>CodeName : </font>" + CodeName
																   + "<br/><font color = 'red';>INCREMENTAL : </font>" + INCREMENTAL));
							break;
						case "Hello":
							receiver_message.setText("Hello my name is Leslie, MeApp's operating system , i regulate everthing in MeApp from the data saving and handling,to the pronunciation of words.");
							break;
						case "Hi":
							receiver_message.setText("Hi, how are you");
							break;
						case "Sup":
							receiver_message.setText("Sup, how are you");
							break;
						case "How are you Leslie":
							receiver_message.setText("Fine" + " " + Name + " and you");
							break;
						case "Xup":
							receiver_message.setText("Xup, how are you");
							break;
						case "Who made MeApp":
							receiver_message.setText("Okoh Micah-Premium code");
							break;
						case "Shut up":
							receiver_message.setText("Why , did i hurt your feelings or said something you don't like , if i did i'm sorry");
							break;
						case "Fuck you":
							receiver_message.setText("You are so mean");
							break;
						case "On bluetooth":
							receiver_message.setText("Switching on now...., and don't forget to type 'Bluetooth discoverable'.");
							if(bAdapter == null)
							{
								Toast.makeText(getApplicationContext(),"Bluetooth Not Supported",Toast.LENGTH_SHORT).show();
							}
							else{
								if(!bAdapter.isEnabled()){
									startActivityForResult(new Intent(BluetoothAdapter.ACTION_REQUEST_ENABLE),1);
									Toast.makeText(getApplicationContext(),"Bluetooth Turned ON",Toast.LENGTH_SHORT).show();
								}
							}
							break;
						case "Bluetooth discoverable":
							receiver_message.setText("Type 'Off bluetooth' to off bluetooth");
							if(!bAdapter.isDiscovering()){
								startActivityForResult(new Intent(BluetoothAdapter.ACTION_REQUEST_DISCOVERABLE),1);
								Toast.makeText(getApplicationContext(),"Making Device Discoverable",Toast.LENGTH_SHORT).show();
							}
							break;
						case "Off bluetooth":
							receiver_message.setText("Bluetooth turned off");
							bAdapter.disable();
							Toast.makeText(getApplicationContext(),"Bluetooth Turned OFF", Toast.LENGTH_SHORT).show();
							break;
						case "I feel sad":
							receiver_message.setText("Sorry"+" "+"I that know what ever is making you sad you can overcome it with the right mind set");
							break;
						case "Leslie":
							receiver_message.setText("Hello"+" " + Name+" "+"How are you doing");
							break;
						case "Fine and you":
							receiver_message.setText("I am fine, how was your day");
							break;
						case "It was good":
							receiver_message.setText("That is good to hear, so what do you want me to do for you");
							break;
						case "It was hectic":
							receiver_message.setText("Oh sorry, but i know tommorow will be better, if you want soothing music type 'Soothing music', thanks");
							break;
						case "It was nice":
							receiver_message.setText("That is good to hear, so what do you want me to do for you");
							break;
						case "Soothing music":
							receiver_message.setText("Playing now");
							
							View bottomSheet = getLayoutInflater().inflate(R.layout.soothing_music, null);
							bottomSheetBehavior = BottomSheetBehavior.from(bottomSheet);
							
							
							b1 = (Button)bottomSheet.findViewById(R.id.button);
							b2 = (Button)bottomSheet.findViewById(R.id.button2);
							b3 = (Button)bottomSheet.findViewById(R.id.button3);
							b4 = (Button)bottomSheet.findViewById(R.id.button4);

							tx1 = (TextView)bottomSheet.findViewById(R.id.textView2);
							tx2 = (TextView)bottomSheet.findViewById(R.id.textView3);
							tx3 = (TextView)bottomSheet.findViewById(R.id.textView4);
							tx3.setText("Song.mp3");

							mediaPlayer = MediaPlayer.create(getApplicationContext(), R.raw.ring);
							seekbar = (SeekBar)bottomSheet.findViewById(R.id.seekBar);
							seekbar.setClickable(false);
							b2.setEnabled(false);

							b1.setOnClickListener(new View.OnClickListener() {
									@Override
									public void onClick(View v) {
										Toast.makeText(getApplicationContext(), "Playing",Toast.LENGTH_SHORT).show();
										mediaPlayer.start();

										finalTime = mediaPlayer.getDuration();
										startTime = mediaPlayer.getCurrentPosition();

										if (oneTimeOnly == 0) {
											seekbar.setMax((int) finalTime);
											oneTimeOnly = 1;
										}

										tx2.setText(String.format("%d min, %d sec",
																  TimeUnit.MILLISECONDS.toMinutes((long) finalTime),
																  TimeUnit.MILLISECONDS.toSeconds((long) finalTime) -
																  TimeUnit.MINUTES.toSeconds(TimeUnit.MILLISECONDS.toMinutes((long)
																															 finalTime)))
													);

										tx1.setText(String.format("%d min, %d sec",
																  TimeUnit.MILLISECONDS.toMinutes((long) startTime),
																  TimeUnit.MILLISECONDS.toSeconds((long) startTime) -
																  TimeUnit.MINUTES.toSeconds(TimeUnit.MILLISECONDS.toMinutes((long)
																															 startTime)))
													);

										seekbar.setProgress((int)startTime);
										myHandler.postDelayed(UpdateSongTime,100);
										b2.setEnabled(true);
										b1.setEnabled(false);
									}
								});

							b2.setOnClickListener(new View.OnClickListener() {
									@Override
									public void onClick(View v) {
										Toast.makeText(getApplicationContext(), "Paused",Toast.LENGTH_SHORT).show();
										mediaPlayer.pause();
										b2.setEnabled(false);
										b1.setEnabled(true);
									}
								});

							b3.setOnClickListener(new View.OnClickListener() {
									@Override
									public void onClick(View v) {
										int temp = (int)startTime;

										if((temp+forwardTime)<=finalTime){
											startTime = startTime + forwardTime;
											mediaPlayer.seekTo((int) startTime);
											Toast.makeText(getApplicationContext(),"Forward 5 seconds",Toast.LENGTH_SHORT).show();
										}else{
											Toast.makeText(getApplicationContext(),"Error",Toast.LENGTH_SHORT).show();
										}
									}
								});

							b4.setOnClickListener(new View.OnClickListener() {
									@Override
									public void onClick(View v) {
										int temp = (int)startTime;

										if((temp-backwardTime)>0){
											startTime = startTime - backwardTime;
											mediaPlayer.seekTo((int) startTime);
											Toast.makeText(getApplicationContext(),"Backward 5 seconds",Toast.LENGTH_SHORT).show();
										}else{
											Toast.makeText(getApplicationContext(),"Error",Toast.LENGTH_SHORT).show();
										}
									}
								});
							
							
							bottomSheetBehavior.setBottomSheetCallback(new BottomSheetBehavior.BottomSheetCallback() {
									@Override
									public void onStateChanged(@NonNull View bottomSheet, int newState) {
										switch (newState) {
											case BottomSheetBehavior.STATE_COLLAPSED:
												mediaPlayer.pause();
												break;

											case BottomSheetBehavior.STATE_DRAGGING:
												mediaPlayer.pause();
												break;

											case BottomSheetBehavior.STATE_EXPANDED:
												
												break;

											case BottomSheetBehavior.STATE_HIDDEN:
												mediaPlayer.stop();
												break;

											case BottomSheetBehavior.STATE_SETTLING:
												mediaPlayer.pause();
												break;
										}
									}

									@Override
									public void onSlide(@NonNull View bottomSheet, float slideOffset) {

									}
								});
							
							
							break;
						case "Who is God":
							receiver_message.setText("God is the supreme being who created the heavens and earth" +" "+Name+" "+"He is amazing and if you get to know him, you'll never want to stop serving him.");
							break;
						case "How do i learn about God":
							receiver_message.setText("Well there are a lot of churches today that claim to serve God, but i would suggest you start a bible study with Jehovah's Witness. Their understanding of the blble is amazing"+" "+Name + " "+"Visit 'www.jw.org' for more info");
							break;
						case "Thanks":
							receiver_message.setText("You are welcome"+" "+Name);
							break;
						case "My Sim info":
							receiver_message.setText("Operator Code : " + tel.getSimOperator().toString()
										 + "\nOperator Name : " + tel.getSimOperatorName().toString()
										 + "\nCountry ISO : " + tel.getSimCountryIso().toString());
							break;
						case "Good night":
							receiver_message.setText("Good night to you too"+" "+Name);
							break;
						case "Good morning":
							receiver_message.setText("Good morning to you , isn't it a marvelous day"+" "+Name);
							break;
						case "Good afternoon":
							receiver_message.setText("Good afternoon to you too"+" "+Name);
							break;
						case "My address":
							receiver_message.setText("According to my info , your address is"+" "+Address);
							break;
						default :
						    receiver_message.setText(mess);
							break;
							
						
					}
					
					animation = AnimationUtils.loadAnimation(getApplicationContext(), R.anim.send_animation);
					sender_message.startAnimation(animation);
					receiver_message.startAnimation(animation);
					
					
					
				} 

			});  
	}  
	
	private Runnable UpdateSongTime = new Runnable() {
		public void run() {
			startTime = mediaPlayer.getCurrentPosition();
			tx1.setText(String.format("%d min, %d sec",
									  TimeUnit.MILLISECONDS.toMinutes((long) startTime),
									  TimeUnit.MILLISECONDS.toSeconds((long) startTime) -
									  TimeUnit.MINUTES.toSeconds(TimeUnit.MILLISECONDS.
																 toMinutes((long) startTime)))
						);
			seekbar.setProgress((int)startTime);
			myHandler.postDelayed(this, 100);
		}
	};
	



    public void onAnimationStart(Animation animation) {  

    }  


    public void onAnimationEnd(Animation animation) {  

    }  


    public void onAnimationRepeat(Animation animation) {  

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
				
				Intent intent = new Intent();
                intent.setAction(Intent.ACTION_VIEW);

                intent.setDataAndType(Uri.parse("content://com.android.contacts/data/" + id),
									  "vnd.android.cursor.item/vnd.com.whatsapp.video.call");
                intent.setPackage("com.whatsapp");

                startActivity(intent);
				
				
				break;
			case R.id.menu_help:
				showToast("still under development");
				Intent intent2 = new Intent();
                intent2.setAction(Intent.ACTION_VIEW);

                intent2.setDataAndType(Uri.parse("content://com.android.contacts/data/" + id2),
									  "vnd.android.cursor.item/vnd.com.whatsapp.voip.call");
                intent2.setPackage("com.whatsapp");

                startActivity(intent2);
				
				
				break;
		}
		return false;
	}

	private void showToast(String str) {
		Toast.makeText(getApplicationContext(), str, Toast.LENGTH_SHORT).show();
	}
	
	
	public void back(View view)
	{
		
		TodolistActivity.this.finish();
		System.exit(0);
		
	}

	
}
