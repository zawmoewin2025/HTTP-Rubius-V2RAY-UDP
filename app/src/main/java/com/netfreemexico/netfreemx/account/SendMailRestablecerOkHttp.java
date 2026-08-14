package com.netfreemexico.netfreemx.account;

import android.app.Activity;
import android.content.Context;
import com.netfreemexico.sshservice.config.Settings;
import com.netfreemexico.netfreemx.listener.OnRegisterListener;
import com.netfreemexico.netfreemx.listener.OnResponseListener;
import com.netfreemexico.netfreemx.util.Utils;
import java.io.IOException;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.FormBody;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import org.json.JSONException;
import org.json.JSONObject;

public class SendMailRestablecerOkHttp {
    private Context context;
    private Activity activity;
    private Settings config;
    private static final String url = "https://app.netfreemexico.com:8080/mailrestablecer.php";
    
    public SendMailRestablecerOkHttp(Context c, Activity ac) {
        context = c;
        activity = ac;
        config = new Settings(context);
    }
    
    public void reestablecer(String correo, OnResponseListener listener) {
        new Thread(new Runnable() {
            @Override
            public void run() {
                OkHttpClient client = new OkHttpClient();
                    
                RequestBody body = new FormBody.Builder()
                        .add("correo", correo)
                        .build();
                    
                Request request = new Request.Builder()
                        .url(url)
                        .post(body)
                        .build();
                    
               client.newCall(request).enqueue(new Callback() {
                   @Override
                   public void onFailure(Call call, IOException e) {
                       
                   }
                   @Override
                   public void onResponse(Call call, Response response) {
                                
                       try {
                           String responseBody = response.body().string();         
                           JSONObject object = new JSONObject(responseBody);
                           boolean issuccess = object.getBoolean("success");
                           String result = object.getString("message");     
                                    
                           if (issuccess != false) {
                               activity.runOnUiThread(new Runnable() {
                                   @Override
                                   public void run() {
                                       listener.onSuccess(result);
                                   } 
                               });
                           } else {
                               activity.runOnUiThread(new Runnable() {
                                   @Override
                                   public void run() {
                                       listener.onError(result);
                                   }
                               });
                           }
                       } catch (JSONException e) {
                           activity.runOnUiThread(new Runnable() {
                               @Override
                               public void run() {
                                   listener.onError(e.getMessage());
                               }    
                           });
                       } catch (IOException e) {
                           listener.onError(e.getMessage());
                       }
                   }                  
               });
            }
        }).start();
    }
}
