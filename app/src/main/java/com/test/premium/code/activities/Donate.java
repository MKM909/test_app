package com.test.premium.code.activities;

import android.os.Bundle;
import android.support.v7.app.AppCompatActivity;
import com.test.premium.code.R;
import android.widget.*;
import android.view.*;
import android.telephony.*;
import android.content.*;
import android.net.*;

public class Donate extends AppCompatActivity {
	
	Button buttonSend;
    EditText textTo;
    EditText textSubject;
    EditText textMessage;
	
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.donate);
		
		
			
			
			
		buttonSend = (Button)findViewById(R.id.buttonSend);
        textMessage = (EditText)findViewById(R.id.editTextMessage);

        buttonSend.setOnClickListener(new View.OnClickListener() {

				@Override
				public void onClick(View v) {

					String to = "okohmicahpremiumcode@gmail.com";
					String subject = "Donation";
					String message = textMessage.getText().toString();

					Intent email = new Intent(Intent.ACTION_SEND);
					email.putExtra(Intent.EXTRA_EMAIL, new String[]{ to});
					//email.putExtra(Intent.EXTRA_CC, new String[]{ to});
					//email.putExtra(Intent.EXTRA_BCC, new String[]{to});
					email.putExtra(Intent.EXTRA_SUBJECT, subject);
					email.putExtra(Intent.EXTRA_TEXT, message);
					//need this to prompts email client only
					email.setType("message/rfc822");
					startActivity(Intent.createChooser(email, "Choose an Email client :"));

				}
			});
			
			
			
    }
	
	
	public void call(View view)
	{
		
		Intent intent = new Intent(Intent.ACTION_DIAL);
		intent.setData(Uri.parse("tel:09126433601"));
		startActivity(intent);
		
		
	}
	
	public void intent(View view)
	{

		Intent i = new Intent(getApplicationContext(),MainActivity.class);
		startActivity(i);

	}
    
	
}
