package com.test.premium.code.activities;

import android.os.Bundle;
import android.support.v7.app.AppCompatActivity;
import com.test.premium.code.R;
import android.support.v4.widget.*;
import android.view.*;
import android.widget.*;
import java.io.*;

public class Goal extends AppCompatActivity {
	SwipeRefreshLayout refresh;
	TextView goal;
	
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.goal);
		
		Toast.makeText(Goal.this,"Don't forget to PULL DOWN",
					   Toast.LENGTH_LONG).show();
		
		
	    goal = (TextView) findViewById(R.id.goal);
		refresh = (SwipeRefreshLayout) findViewById(R.id.refresh);
		refresh.setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener(){

				@Override
				public void onRefresh()
				{
					
					StringBuffer stringBuffer = new StringBuffer();
					try {
						//Attaching BufferedReader to the FileInputStream by the help of InputStreamReader
						BufferedReader inputReader = new BufferedReader(new InputStreamReader(
																			Goal.this.openFileInput("Goal")));
						String inputString;
						//Reading data line by line and storing it into the stringbuffer
						while ((inputString = inputReader.readLine()) != null) {
							stringBuffer.append(inputString + "\n");
						}

					} catch (IOException e) {
						e.printStackTrace();
					}


					goal.setText(stringBuffer.toString());
					
					refresh.setRefreshing(false);
					
					
					// TODO: Implement this method
				}

			
			
			
			
			
		});
		
    }
	
}
