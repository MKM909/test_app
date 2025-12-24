package com.test.premium.code.activities;

import android.os.Bundle;
import android.support.v7.app.AppCompatActivity;
import com.test.premium.code.R;
import android.widget.*;
import android.view.*;
import java.io.*;
import android.content.*;
import android.app.*;

public class AccountNumber extends AppCompatActivity {
	
	
	EditText editTextFileName,editTextData;
    Button saveButton,readButton;
	
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_account);
    
		
		editTextFileName=(EditText)findViewById(R.id.editText1);
        editTextData=(EditText)findViewById(R.id.editText2);
        saveButton=(Button)findViewById(R.id.button1);
        readButton=(Button)findViewById(R.id.button2);

        //Performing Action on Read Button
        saveButton.setOnClickListener(new View.OnClickListener(){

				@Override
				public void onClick(View arg0) {
					String filename=editTextFileName.getText().toString();
					String data=editTextData.getText().toString();

					FileOutputStream fos;
					try {
						fos = AccountNumber.this.openFileOutput(filename, Context.MODE_PRIVATE);
						//default mode is PRIVATE, can be APPEND etc.
						fos.write(data.getBytes());
						fos.close();

						Toast.makeText(AccountNumber.this,filename + " saved",
									   Toast.LENGTH_LONG).show();

					} catch (FileNotFoundException e) {e.printStackTrace();}
					catch (IOException e) {e.printStackTrace();}

				}

			});

        //Performing Action on Read Button
        readButton.setOnClickListener(new View.OnClickListener(){

				@Override
				public void onClick(View arg0) {
					String filename=editTextFileName.getText().toString();
					StringBuffer stringBuffer = new StringBuffer();
					try {
						//Attaching BufferedReader to the FileInputStream by the help of InputStreamReader
						BufferedReader inputReader = new BufferedReader(new InputStreamReader(
																			AccountNumber.this.openFileInput(filename)));
						String inputString;
						//Reading data line by line and storing it into the stringbuffer
						while ((inputString = inputReader.readLine()) != null) {
							stringBuffer.append(inputString + "\n");
						}

					} catch (IOException e) {
						e.printStackTrace();
					}
					//Displaying data on the toast
					Toast.makeText(AccountNumber.this,stringBuffer.toString(),
								   Toast.LENGTH_LONG).show();
								   
								   
					AlertDialog alertDialog = new AlertDialog.Builder(AccountNumber.this).create();
					alertDialog.setTitle(filename);
					alertDialog.setMessage(stringBuffer.toString());
					alertDialog.setButton(AlertDialog.BUTTON_NEUTRAL, "GOT IT", new DialogInterface.OnClickListener() {
							@Override
							public void onClick(DialogInterface dialog, int which) {
								dialog.dismiss();
							}
						});
					alertDialog.show();

				}

			});
    }
}
	


