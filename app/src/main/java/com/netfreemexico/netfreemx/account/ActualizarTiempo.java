package com.netfreemexico.netfreemx.account;


import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import com.android.volley.DefaultRetryPolicy;
import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import com.google.android.gms.common.api.Batch;
import com.netfreemexico.netfreemx.NetFreeMXMainActivity;
import com.netfreemexico.netfreemx.listener.OnUpdateResponse;
import com.netfreemexico.sshservice.config.Settings;
import com.netfreemexico.netfreemx.listener.OnRegisterListener;
import com.netfreemexico.netfreemx.listener.OnResponseListener;
import com.netfreemexico.netfreemx.util.Utils;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

public class ActualizarTiempo {
    private Context context;
    private Activity activity;
    private Settings config;
    SharedPreferences.Editor edit;
    SharedPreferences prefs;
    private static final String url = "https://app.netfreemexico.com:8080/actualizartiempo.php";
    
    public ActualizarTiempo(Context c, Activity ac) {
        context = c;
        activity = ac;
        config = new Settings(context);
        prefs = config.getPrefsPrivate();
        edit = prefs.edit();
    }
    
    public void actualizar(OnUpdateResponse listener) {
        new Thread(new Runnable() {
            @Override
            public void run() {
                RequestQueue request = Volley.newRequestQueue(context);
                int tiempoMaximoEspera = 10000; // 5 segundos
                int intentosMaximos = 0;    
                StringRequest strinrequest = new StringRequest(Request.Method.POST, url,
                        new Response.Listener<String>() {
                            @Override
                            public void onResponse(String response) {
                                try {
                                    JSONObject object = new JSONObject(response);
                                    boolean issuccess = object.getBoolean("success");
                                    boolean islimitreached = object.getBoolean("limitreached");
                                    String result = object.getString("message");
                                    
                                    if (islimitreached != false) {
                                        activity.runOnUiThread(new Runnable() {
                                            @Override
                                            public void run() {
                                                listener.onLimitReached(result);
                                                
                                            }
                                        });
                                        return;
                                    }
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
                                }
                            }
                        },
                        new Response.ErrorListener() {
                            @Override
                            public void onErrorResponse(VolleyError error) {
                                activity.runOnUiThread(new Runnable() {
                                    @Override
                                    public void run() {
                                        listener.onError(error.toString());
                                    }
                                });
                            }
                        }) {
                @Override
                protected Map<String, String> getParams() {
                    Map<String, String> params = new HashMap<>();
                    params.put("tokenid", Utils.gettoken(context));
                    params.put("anuncios", String.valueOf(prefs.getInt(Settings.ADS, 0)));
                    return params;
                }           
                };
                strinrequest.setRetryPolicy(new DefaultRetryPolicy(tiempoMaximoEspera, intentosMaximos, DefaultRetryPolicy.DEFAULT_BACKOFF_MULT));
                request.add(strinrequest);
            }
        }).start();
    }
}
