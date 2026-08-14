package com.netfreemexico.netfreemx.account;
import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import com.android.volley.AuthFailureError;
import com.android.volley.DefaultRetryPolicy;
import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import com.netfreemexico.netfreemx.listener.OnResponse;
import com.netfreemexico.netfreemx.util.Utils;
import com.netfreemexico.sshservice.config.Settings;
import java.io.UnsupportedEncodingException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import org.json.JSONObject;

public class ObtenerTiempo {
    private Context context;
    private Activity activity;
    private Settings config;
    private SharedPreferences prefs;
    private SharedPreferences.Editor edit;
    
    public ObtenerTiempo(Context c, Activity ac) {
        context = c;
        activity = ac;
        config = new Settings(context);
        prefs = config.getPrefsPrivate();
        edit = prefs.edit();
    }
    
    public void obtener(OnResponse listener) {
        Thread checkvolley = new Thread(new Runnable() {
            @Override
            public void run() {
                StringRequest request = new StringRequest(Request.Method.POST, "https://app.netfreemexico.com:8080/checkuser.php",
                    new Response.Listener < String > () {
                        @Override
                        public void onResponse(String response) {
                            try {
                                if (response.contains("does not match")) {
                                    edit.putBoolean(Settings.ACTIVE_USER, false);
                                    edit.apply();    
                                    listener.onNotActive("Usuario no activado, debes mirar un anuncio para activarlo");
                                    listener.onError("usuario no activado");
                                    return;    
                                } else {
                                    edit.putBoolean(Settings.ACTIVE_USER, true);
                                    edit.apply();  
                                }
                                String resultFinal = response.replace("\"", "");
                                if (resultFinal.equals("not exist")) {
                                    listener.onError("error al actualizar"); 
                                    // hacer algo
                                } else {
                                    String fecha = formatDate(resultFinal);
                                    listener.onSuccess(getdias(resultFinal), fecha);
                                    // hacer algo
                                }
                            } catch (Exception e) {
                                listener.onError("error al actualizar");     
                                listener.onException(e.getMessage());
						    	//Toasty.error(MainActivity.this, e.getMessage(), 1, true).show();
                                // manejar error
                            }
                        }
                    }, new Response.ErrorListener() {
                        @Override
                        public void onErrorResponse(VolleyError error) {
                             listener.onError("error al actualizar");    
                             listener.onException(error.getMessage() + error.getLocalizedMessage());
						    //Toasty.error(MainActivity.this,error.toString(), 1, true).show();
                            // manejar error
                        }
                    }) {

                    @Override
                    public Map < String, String > getHeaders() throws AuthFailureError {
                        Map < String, String > headers = new HashMap < > ();
                        headers.put("Content-Type", "application/json;charset=UTF-8");
                        headers.put("Accept", "application/json");
                        return headers;
                    }

                    @Override
                    public byte[] getBody() throws AuthFailureError {
                        try {
                            JSONObject jsonParam = new JSONObject();
                            jsonParam.put("user", Utils.gettoken(context));
                            return jsonParam.toString().getBytes("UTF-8");
                        } catch (JSONException | UnsupportedEncodingException e) {
                            listener.onError("error al actualizar");     
                            listener.onException(e.getMessage());
                            // manejar error
                            return null;
                        }
                    }
                };

                // agregar request a la cola
                RequestQueue queue = Volley.newRequestQueue(context);
                int tiempoMaximoEspera = 5000; // 5 segundos
                int intentosMaximos = 2;
                request.setRetryPolicy(new DefaultRetryPolicy(tiempoMaximoEspera, intentosMaximos, DefaultRetryPolicy.DEFAULT_BACKOFF_MULT));    
                queue.add(request);

            }
        });
        checkvolley.start();
    }
    
    public static int getdias(String datos) {
        try {
            SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
            DateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
            Date hoje = new Date();
            String CurrentDate = dateFormat.format(hoje);
            String data = formatDate(datos);
            Date firstDate = sdf.parse(CurrentDate);
            Date secondDate = sdf.parse(data);

            long diff = secondDate.getTime() - firstDate.getTime();
            TimeUnit time = TimeUnit.DAYS;
            long dias_diferenca = time.convert(diff, TimeUnit.MILLISECONDS);
            int dias_diferenca_int = (int) dias_diferenca;
            return dias_diferenca_int;
            
        } catch (Exception e) {
            return 0;
        }
    }
    
    public static String formatDate(String data){
        String dateStr = data;
        String returnString = "";
        try {
            SimpleDateFormat sdf = new SimpleDateFormat("ddMMyyyy");
            Date date = sdf.parse(dateStr);
            sdf = new SimpleDateFormat("dd/MM/yyyy");
            dateStr = sdf.format(date);
            returnString = dateStr;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return returnString;
    }
}
