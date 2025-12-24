package com.test.premium.code.activities;

import android.os.Bundle;
import android.support.v7.app.AppCompatActivity;
import com.test.premium.code.R;
import android.widget.*;
import java.io.*;
import android.support.v7.app.*;
import android.view.*;
import android.content.*;

public class DialogActivity extends AppCompatActivity {
	
	EditText name;
	EditText phoneNo;
	EditText hobbies;
	EditText accountNo;
	EditText address;
	EditText relatives;
	TextView pname;
	TextView pdetail;
	Button button;
	Button apply;
	FileOutputStream fos;
	
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dialog);
		
		AlertDialog.Builder dialogBuilder = new AlertDialog.Builder(this);
// ...Irrelevant code for customizing the buttons and title
		LayoutInflater inflater = this.getLayoutInflater();
		View dialogView = inflater.inflate(R.layout.dialog, null);
		dialogBuilder.setView(dialogView);
		


		name = (EditText) dialogView.findViewById(R.id.name);
		address = (EditText) dialogView.findViewById(R.id.address);
		phoneNo = (EditText) dialogView.findViewById(R.id.phoneNo);
		hobbies = (EditText) dialogView.findViewById(R.id.hobbies);
		accountNo = (EditText) dialogView.findViewById(R.id.accountNo);
		relatives = (EditText) dialogView.findViewById(R.id.relatives);
		pname = (TextView) dialogView.findViewById(R.id.username);
		pdetail = (TextView) dialogView.findViewById(R.id.persondetails);

		button = (Button) dialogView.findViewById(R.id.submit);
		button.setOnClickListener(new View.OnClickListener() {
				@Override
				public void onClick(View v) 
				{

					String nam = name.getText().toString();
					String add = address.getText().toString();
					String phN = phoneNo.getText().toString();
					String hob = hobbies.getText().toString();
					String acN = accountNo.getText().toString();
					String rel = relatives.getText().toString();
					
					try {
						fos = DialogActivity.this.openFileOutput("Name", Context.MODE_PRIVATE);
						//default mode is PRIVATE, can be APPEND etc.
						fos.write(nam.getBytes());
						fos.close();
						
						fos = DialogActivity.this.openFileOutput("Address", Context.MODE_PRIVATE);
						//default mode is PRIVATE, can be APPEND etc.
						fos.write(add.getBytes());
						fos.close();

						fos = DialogActivity.this.openFileOutput("PhoneNumber", Context.MODE_PRIVATE);
						//default mode is PRIVATE, can be APPEND etc.
						fos.write(phN.getBytes());
						fos.close();

						fos = DialogActivity.this.openFileOutput("Hobbies", Context.MODE_PRIVATE);
						//default mode is PRIVATE, can be APPEND etc.
						fos.write(hob.getBytes());
						fos.close();

						fos = DialogActivity.this.openFileOutput("AccountNumber", Context.MODE_PRIVATE);
						//default mode is PRIVATE, can be APPEND etc.
						fos.write(acN.getBytes());
						fos.close();
						
						fos = DialogActivity.this.openFileOutput("Relatives", Context.MODE_PRIVATE);
						//default mode is PRIVATE, can be APPEND etc.
						fos.write(rel.getBytes());
						fos.close();


					} catch (FileNotFoundException e) {e.printStackTrace();}
					catch (IOException e) {e.printStackTrace();}



				}
			});


		apply = (Button) dialogView.findViewById(R.id.apply);
		apply.setOnClickListener(new View.OnClickListener() {
				@Override
				public void onClick(View v) 
				{
					
					
					Intent i = new Intent(getApplicationContext(),ToolsActivity.class);
					startActivity(i);





				}
			});


		AlertDialog alertDialog = dialogBuilder.create();
		alertDialog.setCanceledOnTouchOutside(false);
	    alertDialog.show();
		
		
		
		
    }
	
}
