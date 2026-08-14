package com.netfreemexico.netfreemx.account;


import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import com.netfreemexico.netfreemx.NetFreeMXMainActivity;
import com.netfreemexico.sshservice.config.Settings;
import com.netfreemexico.netfreemx.listener.OnRegisterListener;
import com.netfreemexico.netfreemx.listener.OnResponseListener;
import com.netfreemexico.netfreemx.util.Utils;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

public class ActualizarToken {
    private Context context;
    private Activity activity;
    private Settings config;
    SharedPreferences.Editor edit;
    SharedPreferences prefs;
    private static final String url = "https://app.netfreemexico.com:8080/actualizartoken.php";
    
    public ActualizarToken(Context c) {
        context = c;
        config = new Settings(context);
        prefs = config.getPrefsPrivate();
        edit = prefs.edit();
    }
    
    public void actualizar(String correo, String token, OnResponseListener listener) {
        new Thread(new Runnable() {
            @Override
            public void run() {
                savetoken(token);
                RequestQueue request = Volley.newRequestQueue(context);
                StringRequest strinrequest = new StringRequest(Request.Method.POST, url,
                        new Response.Listener<String>() {
                            @Override
                            public void onResponse(String response) {
                                try {
                                    JSONObject object = new JSONObject(response);
                                    boolean issuccess = object.getBoolean("success");
                                    String result = object.getString("message");
                                    
                                    if (issuccess != false) {
                                    } else {
                                    }
                                } catch (JSONException e) {
                                }
                            }
                        },
                        new Response.ErrorListener() {
                            @Override
                            public void onErrorResponse(VolleyError error) {
                            }
                        }) {
                @Override
                protected Map<String, String> getParams() {
                    Map<String, String> params = new HashMap<>();
                    params.put("correo", correo);
                    params.put("token", token);
                     
                    return params;
                }           
                };
                request.add(strinrequest);
            }
        }).start();
    }
    
    private void savetoken(String token) {
        edit.putString(Settings.TOKEN_FIREBASE, token);
        edit.apply();
    }
}
