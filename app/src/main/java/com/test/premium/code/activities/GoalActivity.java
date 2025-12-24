package com.test.premium.code.activities;

import android.os.Bundle;
import android.support.v7.app.AppCompatActivity;
import com.test.premium.code.R;
import android.widget.*;
import android.view.*;
import java.io.*;
import android.content.*;
import android.app.*;

public class GoalActivity extends AppCompatActivity {
	EditText editText;
    Button setgoal,checkgoal;
	TextView goal;
	FileOutputStream fos;
	
	
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_goal);
		
		AlertDialog alertDialog = new AlertDialog.Builder(GoalActivity.this).create();
		alertDialog.setTitle("Tip : How to write your goal");
		alertDialog.setMessage("The best way to write your goal to help us better remind you is to follow this example, 'Your goal is to buy a new Phone, it is really cost so you will have to save 44,500 naira, so Micah save your Money!'. In this example you noticed we : 1. We stated our goal using YOUR keyword, 2. We stated the challenge or in this case cost and made it seem like someone was telling us our goal, 3. We used a name but in this case use your name and make it seem like someone is reminding you of the solution to the challenge your goal is facing. So if you follow this pattern it would really help us help you to accomplish you goal. Thanks for downloading😊. ");
		alertDialog.setButton(AlertDialog.BUTTON_NEUTRAL, "GOT IT", new DialogInterface.OnClickListener() {
				@Override
				public void onClick(DialogInterface dialog, int which) {
					dialog.dismiss();
				}
			});
		alertDialog.show();
		
		
		editText=(EditText)findViewById(R.id.editText);
        goal = findViewById(R.id.goal);
		setgoal= findViewById(R.id.setgoal);
		setgoal.setOnClickListener(new View.OnClickListener(){

				@Override
				public void onClick(View arg0) {
					FileOutputStream fos;
					String data = editText.getText().toString();

					try {
						fos = GoalActivity.this.openFileOutput("Goal", Context.MODE_PRIVATE);
						//default mode is PRIVATE, can be APPEND etc.
						fos.write(data.getBytes());
						fos.close();


					} catch (FileNotFoundException e) {e.printStackTrace();}
					catch (IOException e) {e.printStackTrace();}
				}

			});
			
		checkgoal = findViewById(R.id.checkgoal);
		checkgoal.setOnClickListener(new View.OnClickListener(){

				@Override
				public void onClick(View arg0) {
					StringBuffer stringBuffer = new StringBuffer();
					try {
						//Attaching BufferedReader to the FileInputStream by the help of InputStreamReader
						BufferedReader inputReader = new BufferedReader(new InputStreamReader(
																			GoalActivity.this.openFileInput("Goal")));
						String inputString;
						//Reading data line by line and storing it into the stringbuffer
						while ((inputString = inputReader.readLine()) != null) {
							stringBuffer.append(inputString + "\n");
						}

					} catch (IOException e) {
						e.printStackTrace();
					}


					goal.setText(stringBuffer.toString());
					
				}

			});
			
		
    }
	
	
}
