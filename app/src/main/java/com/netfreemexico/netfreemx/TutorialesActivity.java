package com.netfreemexico.netfreemx;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import androidx.appcompat.app.AppCompatActivity;
import android.widget.Toast;
import com.netfreemexico.sshservice.tunnel.TunnelUtils;
import android.view.View;


public class TutorialesActivity extends AppCompatActivity {
    
    ProgressBar cargando;
    WebView miweb;
    private LinearLayout sinnet;
    private RelativeLayout cargarweb;
    private Button recargar;
    
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_tutoriales);
        
        cargando = (ProgressBar) findViewById(R.id.progressBar1);
        
        sinnet = (LinearLayout) findViewById(R.id.nointernetLayout);
        cargarweb = (RelativeLayout) findViewById(R.id.internetLayout);
        recargar = (Button) findViewById(R.id.reloadid);
        recargar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                CheckConnection();
            }
        });
        
        miweb = (WebView) findViewById(R.id.webview01);
        miweb.setWebViewClient(new WebViewClient() {
            @Override
            public void onPageFinished(WebView webView, String str) {
               super.onPageFinished(webView, str);
               cargando.setVisibility(View.GONE);        
            }
                
            @Override
            public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
               super.onPageStarted(webView, str, bitmap);
               cargando.setVisibility(View.VISIBLE);     
            }
                
            @Override
            public void onReceivedError(WebView webView, int i, String str, String str2) {
               //Context applicationContext = TutorialesActivity.this.getApplicationContext();
               Toast.makeText(TutorialesActivity.this, "Sin Conexión a INTERNET, Active el internet e intente de nuevo " + str, 1).show();
            }
                
            @Override
            public boolean shouldOverrideUrlLoading(WebView webView, String str) {
               return true;
            }
        });
        miweb.getSettings().setMixedContentMode(WebSettings.MIXED_CONTENT_ALWAYS_ALLOW);
        miweb.getSettings().setLoadsImagesAutomatically(true);
        miweb.getSettings().setJavaScriptEnabled(true); // Done above
        miweb.getSettings().setJavaScriptCanOpenWindowsAutomatically(true);
        miweb.getSettings().setDomStorageEnabled(true); // Try
        miweb.getSettings().setAllowFileAccess(true);
        miweb.getSettings().setAllowContentAccess(true);
        miweb.getSettings().setAllowFileAccessFromFileURLs(true);
        miweb.getSettings().setSupportZoom(false);
        CheckConnection();
    }
    
    private void CheckConnection() {
        if (TunnelUtils.isOnline(TutorialesActivity.this)) {
            sinnet.setVisibility(View.GONE);
            cargarweb.setVisibility(View.VISIBLE);
            miweb.loadUrl("https://netfreemexico.com");
        } else {
            cargarweb.setVisibility(View.GONE);
            sinnet.setVisibility(View.VISIBLE);
        }
    }
    
    @Override
    public void onBackPressed() {
       if (miweb.canGoBack()) {
          miweb.goBack();
       } else {
          super.onBackPressed();
       }
    }
}
