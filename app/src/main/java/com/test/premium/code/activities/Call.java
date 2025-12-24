package com.test.premium.code.activities;

import android.os.Bundle;
import android.support.v7.app.AppCompatActivity;
import com.test.premium.code.R;
import android.widget.*;
import android.view.*;
import android.content.*;
import android.net.*;
import android.app.*;

public class Call extends AppCompatActivity {
	
	EditText edittext1;
    Button button1;
	
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.call);
		
		edittext1=(EditText)findViewById(R.id.editText1);
        button1=(Button)findViewById(R.id.button1);

        //Performing action on button click
        button1.setOnClickListener(new View.OnClickListener(){

				@Override
				public void onClick(View arg0) {
					String number=edittext1.getText().toString();
					
					try{
					
					Intent callIntent = new Intent(Intent.ACTION_DIAL);
					callIntent.setData(Uri.parse("tel:"+number));
					startActivity(callIntent);
					
					} catch(ActivityNotFoundException e)
					{
						Toast.makeText(getApplicationContext(),"Error in your phone call"+e.getMessage(),Toast.LENGTH_LONG).show();
						
					}
				}

			});
    }
}
    
	
