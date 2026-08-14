package com.netfreemexico.netfreemx.account;
import android.app.Activity;
import android.content.Context;
import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import com.netfreemexico.sshservice.config.Settings;
import com.netfreemexico.netfreemx.listener.OnRegisterListener;
import com.netfreemexico.netfreemx.util.Utils;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

public class Registrar {
    private Context context;
    private Activity activity;
    private Settings config;
    private static final String url = "https://app.netfreemexico.com:8080/registrar.php";
    
    public Registrar(Context c, Activity ac) {
        context = c;
        activity = ac;
        config = new Settings(context);
    }
    
    public void registrar(String nombre, String correo, String contrasena, String numero, OnRegisterListener registerlistener) {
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
                                        activity.runOnUiThread(new Runnable() {
                                            @Override
                                            public void run() {
                                                registerlistener.onSuccess(result);
                                            }
                                        });
                                    } else {
                                        activity.runOnUiThread(new Runnable() {
                                            @Override
                                            public void run() {
                                                registerlistener.onError(result);
                                            }
                                        });
                                    }
                                } catch (JSONException e) {
                                    activity.runOnUiThread(new Runnable() {
                                        @Override
                                        public void run() {
                                            registerlistener.onError(e.getMessage());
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
                                        registerlistener.onError(error.getMessage());
                                    }
                                });
                            }
                        }) {
                 @Override
                 protected Map<String, String> getParams() {
                     Map<String, String> params = new HashMap<>();
                     params.put("nombre", nombre);
                     params.put("correo_electronico", correo);
                     params.put("contrasena", contrasena);
                     params.put("numero_telefono", numero);
                     params.put("token_firebase", config.getPrivString(Settings.TOKEN_FIREBASE));
                     params.put("tokenid", Utils.gettoken(context));
                     
                     return params;
                 }           
                 };
                 request.add(strinrequest);
            }
        }).start();
    }
}
