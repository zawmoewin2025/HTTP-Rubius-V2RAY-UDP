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

public class ActivarUser {
    private Context context;
    private Activity activity;
    private Settings config;
    SharedPreferences.Editor edit;
    SharedPreferences prefs;
    private static final String url = "https://app.netfreemexico.com:8080/activaruser.php";
    
    public ActivarUser(Context c, Activity ac) {
        context = c;
        activity = ac;
        config = new Settings(context);
        prefs = config.getPrefsPrivate();
        edit = prefs.edit();
    }
    
    public void activar(OnResponseListener listener) {
        new Thread(new Runnable() {
            @Override
            public void run() {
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
                                        listener.onSuccess(result);
                                    } else {
                                        listener.onError(result);
                                    }
                                } catch (JSONException e) {
                                    listener.onError(e.getMessage());
                                }
                            }
                        },
                        new Response.ErrorListener() {
                            @Override
                            public void onErrorResponse(VolleyError error) {
                                listener.onError(error.getLocalizedMessage());
                            }
                        }) {
                @Override
                protected Map<String, String> getParams() {
                    Map<String, String> params = new HashMap<>();
                    params.put("tokenid", Utils.gettoken(context));
                     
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
