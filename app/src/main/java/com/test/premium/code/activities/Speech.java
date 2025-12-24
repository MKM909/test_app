package com.test.premium.code.activities;

import android.os.Bundle;
import android.support.v7.app.AppCompatActivity;
import com.test.premium.code.R;
import android.speech.tts.TextToSpeech;
import android.widget.*;
import java.util.*;
import android.view.View.*;
import android.view.*;
import android.os.*;
import android.support.v4.widget.*;
import android.content.*;

public class Speech extends AppCompatActivity {
	TextToSpeech textToSpeech;
	EditText editText;
	ImageView speak;
	ImageView back;
	ProgressBar pb;
	private Handler handler = new Handler();
	private int progressStatus = 0;
	SwipeRefreshLayout refresh;
	
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_text_to_speech);
		
		back = findViewById(R.id.back);
		back.setOnClickListener(new View.OnClickListener() 
		{
			@Override
			public void onClick(View view){
				Intent i = new Intent(getApplicationContext(),MainActivity.class);
				startActivity(i);
				
			}
			
			
		});
		
		refresh = (SwipeRefreshLayout) findViewById(R.id.refresh);
		refresh.setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener(){

				@Override
				public void onRefresh()
				{
					Intent i = new Intent(getApplicationContext(),Speech.class);
					startActivity(i);

					
					refresh.setRefreshing(false);


					// TODO: Implement this method
				}
			});
		
		editText = findViewById(R.id.editText);
		textToSpeech = new TextToSpeech(getApplicationContext(),new TextToSpeech.OnInitListener() 
		{
			@Override
			public void onInit(int status) 
			{
			
				if(status != TextToSpeech.ERROR) 
					
					{
						
						
					    textToSpeech.setLanguage(Locale.ITALY);
						
						
					}
				
				
			}
			
			
			
		});
		
		
		

        
		
		speak = findViewById(R.id.speak);
		speak.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View v)
			{
				String toSpeak = editText.getText().toString();
				textToSpeech.speak(toSpeak, TextToSpeech.QUEUE_FLUSH, null);
			    progressStatus = 0;
				
				new Thread(new Runnable() {
						@Override
						public void run() {
							
							int lenght = editText.getText().toString().length();

							while(progressStatus < lenght){


								// Update the progress status
								progressStatus +=1;

								// Try to sleep the thread for 20 milliseconds

								try{
									Thread.sleep(20);
								}catch(InterruptedException e){
									e.printStackTrace();
								}

								// Update the progress bar

								handler.post(new Runnable() {
										@Override
										public void run() {
											pb.setProgress(progressStatus);

										}
									});
							}
						}
					}).start();
				
			}
			
			
			
		});
		
		pb = findViewById(R.id.progress);
		

		// Start the lengthy operation in a background thread

		
		
		
    }

	@Override
	protected void onPause()
	{
		if(textToSpeech != null){
			textToSpeech.stop();
			textToSpeech.shutdown();
			 
			
			
		}
		
		
		// TODO: Implement this method
		super.onPause();
	}

	
}
