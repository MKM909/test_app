package com.test.premium.code.activities;

import android.os.Bundle;
import android.support.v7.app.AppCompatActivity;
import com.test.premium.code.R;
import android.widget.*;
import android.app.*;
import android.webkit.*;
import android.view.*;
import android.content.*;
import android.support.v4.widget.*;

public class NewsActivity extends AppCompatActivity {
	SwipeRefreshLayout refresh1;
	SwipeRefreshLayout refresh2;
	SwipeRefreshLayout refresh3;
	
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_news);
		
		TabHost th = (TabHost) findViewById(R.id.host);
		th.setup();
		TabHost.TabSpec spec = th.newTabSpec("Tab one");
		spec.setContent(R.id.tab1);
		spec.setIndicator("Celebrity News");
		th.addTab(spec);

		spec = th.newTabSpec("Tab Two");
		spec.setContent(R.id.tab2);
		spec.setIndicator("Health Care News");
		th.addTab(spec);

		spec = th.newTabSpec("Tab Three");
		spec.setContent(R.id.tab3);
		spec.setIndicator("Breaking News");
		th.addTab(spec);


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
		web_view.getSettings().setAppCachePath(getApplicationContext().getFilesDir().getAbsolutePath() + "/cache");
		web_view.loadUrl("https://www.gistreel.com/");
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
		


		final ProgressDialog progressDialog2 = new ProgressDialog(this);
		progressDialog2.setMessage("Loading Data...");
		progressDialog2.setCancelable(false);
		final WebView web_view2 = findViewById(R.id.web_view2);
		web_view2.requestFocus();
		web_view2.getSettings().setBuiltInZoomControls(true);
		web_view2.canGoBack();//Gets whether this webView has a back history item.
		web_view2.canGoBackOrForward(1);//Gets whether the page can go back or forward the given number of steps.
		web_view2.canGoForward();//Gets whether this webView has a back history item.
		web_view2.goBack();
		web_view2.goBackOrForward(1);
		web_view2.goForward();
		web_view2.setScrollBarStyle(5);
		web_view2.getSettings().setSafeBrowsingEnabled(true);
		web_view2.getSettings().getSafeBrowsingEnabled();
		web_view2.getSettings().setSupportZoom(true);
		web_view2.getSettings().setBuiltInZoomControls(true);
		web_view2.getSettings().setDisplayZoomControls(false);
		web_view2.getSettings().setLoadWithOverviewMode(true);
		web_view2.getSettings().setUseWideViewPort(true);
		web_view2.getSettings().setDisplayZoomControls(true);
		web_view2.getSettings().getDisplayZoomControls();
		web_view2.getSettings().setJavaScriptEnabled(true);
		web_view2.getSettings().setAppCachePath(getApplicationContext().getFilesDir().getAbsolutePath() + "/cache");
		web_view2.loadUrl("https://www.nih.gov");
		web_view2.setWebViewClient(new WebViewClient() {
				@Override
				public boolean shouldOverrideUrlLoading(WebView view, String url) {
					view.loadUrl(url);
					return true;
				}
			});
		web_view2.setWebChromeClient(new WebChromeClient() {
				public void onProgressChanged(WebView view, int progress) {
					if (progress < 100) {
						progressDialog.show();
					}
					if (progress == 100) {
						progressDialog.dismiss();
					}
				}
			});
		refresh2 = (SwipeRefreshLayout) findViewById(R.id.refresh2);
		refresh2.setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener(){

				@Override
				public void onRefresh()
				{

					web_view2.reload();

					refresh2.setRefreshing(false);


					// TODO: Implement this method
				}
			});


		final ProgressDialog progressDialog3 = new ProgressDialog(this);
		progressDialog3.setMessage("Loading Data...");
		progressDialog3.setCancelable(false);
		final WebView web_view3 = findViewById(R.id.web_view3);
		web_view3.requestFocus();
		web_view3.getSettings().setBuiltInZoomControls(true);
		web_view3.canGoBack();//Gets whether this webView has a back history item.
		web_view3.canGoBackOrForward(1);//Gets whether the page can go back or forward the given number of steps.
		web_view3.canGoForward();//Gets whether this webView has a back history item.
		web_view3.goBack();
		web_view3.goBackOrForward(1);
		web_view3.goForward();
		web_view3.setScrollBarStyle(5);
		web_view3.getSettings().setSafeBrowsingEnabled(true);
		web_view3.getSettings().getSafeBrowsingEnabled();
		web_view3.getSettings().setSupportZoom(true);
		web_view3.getSettings().setBuiltInZoomControls(true);
		web_view3.getSettings().setDisplayZoomControls(false);
		web_view3.getSettings().setLoadWithOverviewMode(true);
		web_view3.getSettings().setUseWideViewPort(true);
		web_view3.getSettings().setDisplayZoomControls(true);
		web_view3.getSettings().getDisplayZoomControls();
		web_view3.getSettings().setJavaScriptEnabled(true);
		web_view3.getSettings().setAppCachePath(getApplicationContext().getFilesDir().getAbsolutePath() + "/cache");
		web_view3.loadUrl("https://www.vanguardngr.com");
		web_view3.setWebViewClient(new WebViewClient() {
				@Override
				public boolean shouldOverrideUrlLoading(WebView view, String url) {
					view.loadUrl(url);
					return true;
				}
			});
		web_view3.setWebChromeClient(new WebChromeClient() {
				public void onProgressChanged(WebView view, int progress) {
					if (progress < 100) {
						progressDialog.show();
					}
					if (progress == 100) {
						progressDialog.dismiss();
					}
				}
			});
		refresh3 = (SwipeRefreshLayout) findViewById(R.id.refresh2);
		refresh3.setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener(){

				@Override
				public void onRefresh()
				{

					web_view3.reload();

					refresh2.setRefreshing(false);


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
