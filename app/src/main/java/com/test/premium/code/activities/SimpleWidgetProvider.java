package com.test.premium.code.activities;

import android.os.Bundle;
import android.support.v7.app.AppCompatActivity;
import com.test.premium.code.R;
import android.appwidget.*;
import android.content.*;
import android.widget.*;
import java.util.*;
import android.app.*;
import java.io.*;

public class SimpleWidgetProvider extends AppCompatActivity {
	Context context;
	AppWidgetManager appWidgetManager;
	int[] appWidgetIds;
	
	
	@Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
		
		StringBuffer stringBuffer = new StringBuffer();
		try {
			//Attaching BufferedReader to the FileInputStream by the help of InputStreamReader
			BufferedReader inputReader = new BufferedReader(new InputStreamReader(
																SimpleWidgetProvider.this.openFileInput("Goal")));
			String inputString;
			//Reading data line by line and storing it into the stringbuffer
			while ((inputString = inputReader.readLine()) != null) {
				stringBuffer.append(inputString + "\n");
			}

		} catch (IOException e) {
			e.printStackTrace();
		}

		final int count = appWidgetIds.length;

		for (int i = 0; i < count; i++) {
			int widgetId = appWidgetIds[i];
			String number = String.format("%03d", (new Random().nextInt(900) + 100));

			RemoteViews remoteViews = new RemoteViews(context.getPackageName(), R.layout.simple_widget);
			remoteViews.setTextViewText(R.id.textView, stringBuffer.toString());
			


			Intent intent = new Intent(context, SimpleWidgetProvider.class);
			intent.setAction(AppWidgetManager.ACTION_APPWIDGET_UPDATE);
			intent.putExtra(AppWidgetManager.EXTRA_APPWIDGET_IDS, appWidgetIds);
			PendingIntent pendingIntent = PendingIntent.getBroadcast(context, 0, intent, PendingIntent.FLAG_UPDATE_CURRENT);
			remoteViews.setOnClickPendingIntent(R.id.actionButton, pendingIntent);
			appWidgetManager.updateAppWidget(widgetId, remoteViews);
		}

			
        
    }

	
}
