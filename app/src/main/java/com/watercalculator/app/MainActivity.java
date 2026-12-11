package com.watercalculator.app;
import android.app.Activity;
import android.os.Bundle;
import android.webkit.WebView;
import android.webkit.WebChromeClient;
import android.webkit.WebViewClient;
import android.view.View;
public class MainActivity extends Activity {
 @Override public void onCreate(Bundle state) { super.onCreate(state); WebView w=new WebView(this); w.getSettings().setJavaScriptEnabled(true); w.getSettings().setDomStorageEnabled(true); w.setWebChromeClient(new WebChromeClient()); w.setWebViewClient(new WebViewClient()); w.setFitsSystemWindows(true); setContentView(w); w.loadUrl("file:///android_asset/index.html"); }
}
