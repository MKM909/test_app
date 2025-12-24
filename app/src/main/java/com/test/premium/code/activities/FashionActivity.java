package com.test.premium.code.activities;

import android.os.Bundle;
import android.support.v7.app.AppCompatActivity;
import com.test.premium.code.R;
import android.app.*;
import android.webkit.*;
import android.view.*;
import android.content.*;
import android.support.v4.widget.*;

public class FashionActivity extends AppCompatActivity {
	SwipeRefreshLayout refresh1;
	SwipeRefreshLayout refresh2;
	
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_fashion);
		
		
		final ProgressDialog progressDialog = new ProgressDialog(this);
		progressDialog.setMessage("Loading Data...");
		progressDialog.setCancelable(false);
		final WebView web_view = findViewById(R.id.web_view);
		web_view.requestFocus();
		web_view.getSettings().setBuiltInZoomControls(true);
		web_view.canGoBack();//Gets whether this webView has a back history item.
		web_view.canGoBackOrForward(1);//Gets whether the page can go back or forward the given number of steps.
		web_view.canGoForward();//Gets whether this webView has a back history item.
		web_view.goBack();
		web_view.goBackOrForward(1);
		web_view.goForward();
		web_view.setScrollBarStyle(5);
		web_view.getSettings().setSafeBrowsingEnabled(true);
		web_view.getSettings().getSafeBrowsingEnabled();
		web_view.getSettings().setSupportZoom(true);
		web_view.getSettings().setBuiltInZoomControls(true);
		web_view.getSettings().setDisplayZoomControls(false);
		web_view.getSettings().setLoadWithOverviewMode(true);
		web_view.getSettings().setUseWideViewPort(true);
		web_view.getSettings().setDisplayZoomControls(true);
		web_view.getSettings().getDisplayZoomControls();
		web_view.getSettings().setJavaScriptEnabled(true);
		web_view.getSettings().setAppCachePath(getApplicationContext().getFilesDir().getAbsolutePath() + "/cache");		web_view.loadUrl("https://www.bellanaija.com/");
		web_view.setWebViewClient(new WebViewClient() {
				@Override
				public boolean shouldOverrideUrlLoading(WebView view, String url) {
					view.loadUrl(url);
					return true;
				}
			});
		web_view.setWebChromeClient(new WebChromeClient() {
				public void onProgressChanged(WebView view, int progress) {
					if (progress < 100) {
						progressDialog.show();
					}
					if (progress == 100) {
						progressDialog.dismiss();
					}
				}
			});
			
		refresh1 = (SwipeRefreshLayout) findViewById(R.id.refresh1);
		refresh1.setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener(){

				@Override
				public void onRefresh()
				{

					web_view.reload();

					refresh1.setRefreshing(false);


					// TODO: Implement this method
				}
			});
    }
	
	public void intent(View view)
	{

		Intent i = new Intent(getApplicationContext(),MainActivity.class);
		startActivity(i);

	}
	
}
