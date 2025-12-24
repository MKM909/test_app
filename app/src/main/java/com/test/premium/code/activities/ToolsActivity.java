package com.test.premium.code.activities;

import android.os.Bundle;
import android.support.v7.app.AppCompatActivity;
import com.test.premium.code.R;
import android.support.v7.app.*;
import android.view.*;
import android.widget.*;
import android.content.*;
import java.io.*;
import android.text.*;
import android.support.v7.widget.*;

public class ToolsActivity extends AppCompatActivity {
	TextView details;
	TextView username;
	FileOutputStream fos;
	
	
	
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_tools);
		
		
		
		
		
		StringBuffer stringBuffer = new StringBuffer();
		try {
			//Attaching BufferedReader to the FileInputStream by the help of InputStreamReader
			BufferedReader inputReader = new BufferedReader(new InputStreamReader(
																ToolsActivity.this.openFileInput("Name")));
			String inputString;
			//Reading data line by line and storing it into the stringbuffer
			while ((inputString = inputReader.readLine()) != null) {
				stringBuffer.append(inputString + "\n");
			}

		} catch (IOException e) {
			e.printStackTrace();
			
			Intent i = new Intent(getApplicationContext(),DialogActivity.class);
			startActivity(i);
			
			
		}
		
		
	}
		
		
		
		
		
		
		
    
		
		
	
	public void accountnumber(View view)
	{

		Intent i = new Intent(getApplicationContext(),AccountNumber.class);
		startActivity(i);

	}
	
	public void call(View view)
	{

		Intent i = new Intent(getApplicationContext(),Call.class);
		startActivity(i);

	}
	
	public void contact(View view)
	{

		Intent i = new Intent(getApplicationContext(),ContactActivity.class);
		startActivity(i);

	}
	
	public void profile(View view)
	{

		Intent i = new Intent(getApplicationContext(),DialogActivity.class);
		startActivity(i);

	}
	
	public void goal(View view)
	{

		Intent i = new Intent(getApplicationContext(),GoalActivity.class);
		startActivity(i);

	}
	
	
	
	public void show(View view)
	{
		
		
		
		//For name
		
		
		StringBuffer stringBuffer = new StringBuffer();
		try {
			//Attaching BufferedReader to the FileInputStream by the help of InputStreamReader
			BufferedReader inputReader = new BufferedReader(new InputStreamReader(
																ToolsActivity.this.openFileInput("Name")));
			String inputString;
			//Reading data line by line and storing it into the stringbuffer
			while ((inputString = inputReader.readLine()) != null) {
				stringBuffer.append(inputString + "\n");
			}

		} catch (IOException e) {
			e.printStackTrace();
		}
		
		
		String name = stringBuffer.toString();
		
		
		//For PhoneNumber
		
		
		StringBuffer stringPhone = new StringBuffer();
		try {
			//Attaching BufferedReader to the FileInputStream by the help of InputStreamReader
			BufferedReader inputReader = new BufferedReader(new InputStreamReader(
																ToolsActivity.this.openFileInput("PhoneNumber")));
			String inputString;
			//Reading data line by line and storing it into the stringbuffer
			while ((inputString = inputReader.readLine()) != null) {
				stringPhone.append(inputString + "\n");
			}

		} catch (IOException e) {
			e.printStackTrace();
		}


		StringBuffer phoneNo = stringPhone;
		
		
		
		//For Address


		StringBuffer stringAddress = new StringBuffer();
		try {
			//Attaching BufferedReader to the FileInputStream by the help of InputStreamReader
			BufferedReader inputReader = new BufferedReader(new InputStreamReader(
																ToolsActivity.this.openFileInput("Address")));
			String inputString;
			//Reading data line by line and storing it into the stringbuffer
			while ((inputString = inputReader.readLine()) != null) {
				stringAddress.append(inputString + "\n");
			}

		} catch (IOException e) {
			e.printStackTrace();
		}


		String address = stringAddress.toString();
		
		
		
		
		//For AccountNumber


		StringBuffer stringAccount = new StringBuffer();
		try {
			//Attaching BufferedReader to the FileInputStream by the help of InputStreamReader
			BufferedReader inputReader = new BufferedReader(new InputStreamReader(
																ToolsActivity.this.openFileInput("AccountNumber")));
			String inputString;
			//Reading data line by line and storing it into the stringbuffer
			while ((inputString = inputReader.readLine()) != null) {
				stringAccount.append(inputString + "\n");
			}

		} catch (IOException e) {
			e.printStackTrace();
		}


		String accountNo = stringAccount.toString();
		
		
		
		//For Hobbies


		StringBuffer stringHobby = new StringBuffer();
		try {
			//Attaching BufferedReader to the FileInputStream by the help of InputStreamReader
			BufferedReader inputReader = new BufferedReader(new InputStreamReader(
																ToolsActivity.this.openFileInput("Hobbies")));
			String inputString;
			//Reading data line by line and storing it into the stringbuffer
			while ((inputString = inputReader.readLine()) != null) {
				stringHobby.append(inputString + "\n");
			}

		} catch (IOException e) {
			e.printStackTrace();
		}


		String hobby = stringHobby.toString();
		
		
		
		//For Relatives


		StringBuffer stringRel = new StringBuffer();
		try {
			//Attaching BufferedReader to the FileInputStream by the help of InputStreamReader
			BufferedReader inputReader = new BufferedReader(new InputStreamReader(
																ToolsActivity.this.openFileInput("Relatives")));
			String inputString;
			//Reading data line by line and storing it into the stringbuffer
			while ((inputString = inputReader.readLine()) != null) {
				stringRel.append(inputString + "\n");
			}

		} catch (IOException e) {
			e.printStackTrace();
		}


		String rel = stringRel.toString();
		
		
		
		
		username = (TextView) findViewById(R.id.username);
		username.setText(name);
		details = (TextView) findViewById(R.id.details);
		details.setText(Html.fromHtml("<br/><font color = 'red';>Name : </font>" + name
								    + "<br/><font color = 'red';>Phone Number : </font>" + phoneNo
								    + "<br/><font color = 'red';>Address : </font>" + address
								    + "<br/><font color = 'red';>Hobbies : </font>" + hobby
									+ "<br/><font color = 'red';>Account Number : </font>" + accountNo
									+ "<br/><font color = 'red';>Relatives : </font>" + rel));
								   
    }
	
	public void hide(View view)
	{

		details = (TextView) findViewById(R.id.details);
		details.setText("Nothing to display☺😃😄🤐🤐");
		username = (TextView) findViewById(R.id.username);
		username.setText("🤐🤐🤐🤐🤐 Nothing to display");
		
	}
	
		
	
		
	
}
		
		
		
		
		
		
		
		
	

	
