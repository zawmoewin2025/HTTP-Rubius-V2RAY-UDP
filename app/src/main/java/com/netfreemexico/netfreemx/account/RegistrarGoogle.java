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
import com.netfreemexico.netfreemx.listener.OnRegisterListenerGoogle;
import com.netfreemexico.netfreemx.listener.OnResponseListener;
import com.netfreemexico.sshservice.config.Settings;
import com.netfreemexico.netfreemx.listener.OnRegisterListener;
import com.netfreemexico.netfreemx.util.Utils;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

public class RegistrarGoogle {
    private Context context;
    private Activity activity;
    private Settings config;
    private SharedPreferences.Editor edit;
    private SharedPreferences prefs;
    private static final String url = "https://app.netfreemexico.com:8080/googlelogin.php";
    
    public RegistrarGoogle(Context c, Activity ac) {
        context = c;
        activity = ac;
        config = new Settings(context);
        prefs = config.getPrefsPrivate();
        edit = prefs.edit();
    }
    
    public void registrar(String nombre, String correo, String numero, String imagenurl, OnRegisterListenerGoogle registerlistener) {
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
                                    boolean verificar = object.getBoolean("verificar");
                                    String result = object.getString("message");
                                    String imagenbase = "";
                                    
                                    if (issuccess != false) {
                                        if (verificar == false) {
                                            String token_firebase = object.getString("token_firebase");
                                            String nombre = object.getString("nombre");
                                            String correo_base = object.getString("correo");
                                            imagenbase = object.getString("imagen_url");
                                            String fecha = object.getString("fecha_registro");
                                            String hora = object.getString("hora_registro");
                                            String numero = object.getString("numero_telefono");
                                            if (!token_firebase.equals(config.getPrivString(Settings.TOKEN_FIREBASE))) {
                                                ActualizarToken updatetoken = new ActualizarToken(context);
                                                updatetoken.actualizar(correo_base, config.getPrivString(Settings.TOKEN_FIREBASE), new OnResponseListener() {
                                                    @Override
                                                    public void onSuccess(String result){
                                                        
                                                    }
                                                    @Override
                                                    public void onError(String error) {
                    
                                                    }
                                                });
                                            }
                                            savedatos(nombre, "", correo_base, numero,fecha, hora, imagenbase);    
                                        }
                                        activity.runOnUiThread(new Runnable() {
                                            @Override
                                            public void run() {
                                                if (verificar != false) {
                                                    registerlistener.onSuccess(result, true);
                                                } else {
                                                    registerlistener.onSuccess(result, false);
                                                }
                                                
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
                     if (numero == null) {
                         params.put("numero_telefono", "no disponible");
                     } else {
                         params.put("numero_telefono", numero);
                     }
                     params.put("imagen_url", imagenurl);
                     params.put("correo_electronico", correo);
                     params.put("token_firebase", config.getPrivString(Settings.TOKEN_FIREBASE));
                     params.put("tokenid", Utils.gettoken(context));
                     
                     return params;
                 }           
                 };
                 request.add(strinrequest);
            }
        }).start();
    }
    
    private void savedatos(String nombre, String apellidos, String correo, String numero, String fecha, String hora, String imagenusuario) {
        edit.putString(Settings.NOMBRE, nombre);
        edit.putString(Settings.APELLIDOS, apellidos);
        edit.putString(Settings.CORREO_ELECTRONICO, correo);
        edit.putString(Settings.NUMERO_TELEFONO, numero);
        edit.putString(Settings.FECHA_REGISTRO, fecha);
        edit.putString(Settings.HORA_REGISTRO, hora);
        edit.putBoolean(Settings.LOG, true);
        edit.putString(Settings.IMAGEN_URL, imagenusuario);
        edit.apply();
    }
}
