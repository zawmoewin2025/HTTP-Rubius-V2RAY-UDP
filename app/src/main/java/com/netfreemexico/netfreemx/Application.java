package com.netfreemexico.netfreemx;


import android.app.ProgressDialog;
import android.content.Context;
import android.os.AsyncTask;

import com.netfreemexico.netfreemx.listener.ResultListener;
import com.netfreemexico.netfreemx.util.ProtectedString;
import org.json.JSONException;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

public class Application extends AsyncTask<String, String, String> {

    private Context context;
    private ResultListener listener;
    private boolean isOnCreate;
    private String weburl;
	
    public Application(Context context, String urlweb, ResultListener listener) {
        this.context = context;
        this.listener = listener;
        this.weburl = urlweb;
    }

    @Override
    protected String doInBackground(String... strings) {
        try {
            StringBuilder sb = new StringBuilder();
			URL url = new URL(weburl);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setConnectTimeout(30000);
            conn.setReadTimeout(30000);
            conn.setRequestMethod("GET");
            conn.connect();

            BufferedReader br = new BufferedReader(new InputStreamReader(conn.getInputStream()));
            String response;

            while ((response = br.readLine()) != null) {
                sb.append(response);
            }
			return sb.toString();
        } catch (Exception e) {
            e.printStackTrace();
            listener.onError(e);
            return "Error on getting data: " + e.getMessage();

        }
    }

    @Override
    protected void onPreExecute() {
        super.onPreExecute();
        
    }

    @Override
    protected void onPostExecute(String s) {
        super.onPostExecute(s);
        if (listener != null) {
            listener.onSuccess(s, true);
        }
    }
}
