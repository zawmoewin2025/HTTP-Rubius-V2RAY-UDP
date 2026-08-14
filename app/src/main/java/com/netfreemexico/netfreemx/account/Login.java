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
import com.netfreemexico.netfreemx.listener.OnLoginListener;
import com.netfreemexico.sshservice.config.Settings;
import com.netfreemexico.netfreemx.listener.OnRegisterListener;
import com.netfreemexico.netfreemx.listener.OnResponseListener;
import com.netfreemexico.netfreemx.util.Utils;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

public class Login {
    private Context context;
    private Activity activity;
    private Settings config;
    private SharedPreferences.Editor edit;
    private SharedPreferences prefs;
    private static final String url = "https://app.netfreemexico.com:8080/login.php";
    
    public Login(Context c, Activity ac) {
        context = c;
        activity = ac;
        config = new Settings(context);
        prefs = config.getPrefsPrivate();
        edit = prefs.edit();
    }
    
    public void login(String correo, String contrasena, OnLoginListener listener) {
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
                                    boolean passwordincorrect = object.getBoolean("passwordincorrect");
                                    String result = object.getString("message");
                                    
                                    if (issuccess != false) {
                                        String token_firebase = object.getString("token_firebase");
                                        String nombre = object.getString("nombre");
                                        String correo_base = object.getString("correo");
                                        String imagen_url = object.getString("imagen_url");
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
                                        savedatos(nombre, "", correo_base, numero,fecha, hora, imagen_url);
                                        
                                        activity.runOnUiThread(new Runnable() {
                                            @Override
                                            public void run() {
                                                listener.onSuccess(result);
                                                
                                            }
                                        });
                                    } else if (passwordincorrect != false) {
                                        activity.runOnUiThread(new Runnable() {
                                            @Override
                                            public void run() {
                                                listener.onPasswordIncorrect(result);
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
                                            listener.onError("JSON Error: " + e.getMessage());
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
                                        listener.onError(error.getMessage());
                                    }
                                });
                            }
                        }) {
                 @Override
                 protected Map<String, String> getParams() {
                     Map<String, String> params = new HashMap<>();
                     params.put("usuario", correo);
                     params.put("contrasena", contrasena);
                     
                     return params;
                 }           
                 };
                 request.add(strinrequest);
            }
        }).start();
    }
    
    private void savedatos(String nombre, String apellidos, String correo, String numero, String fecha, String hora, String userimagen) {
        edit.putString(Settings.NOMBRE, nombre);
        edit.putString(Settings.APELLIDOS, apellidos);
        edit.putString(Settings.CORREO_ELECTRONICO, correo);
        edit.putString(Settings.IMAGEN_URL, userimagen);
        edit.putString(Settings.NUMERO_TELEFONO, numero);
        edit.putString(Settings.FECHA_REGISTRO, fecha);
        edit.putString(Settings.HORA_REGISTRO, hora);
        edit.putBoolean(Settings.LOG, true);
        edit.apply();
    }
}
