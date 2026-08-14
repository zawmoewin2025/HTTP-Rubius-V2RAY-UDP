package com.netfreemexico.netfreemx.account;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import com.netfreemexico.netfreemx.listener.OnResponse;
import com.netfreemexico.netfreemx.listener.OnResponseListener;
import com.netfreemexico.netfreemx.listener.OnUpdateResponse;
import com.netfreemexico.netfreemx.util.Utils;
import com.netfreemexico.sshservice.config.Settings;
import java.io.IOException;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import org.json.JSONException;
import org.json.JSONObject;
import java.net.URL;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.TimeUnit;

public class ObtenerTiempoOkHttp {
	private Context context;
	private Activity activity;
    private Settings config;
    private SharedPreferences prefs;
    private SharedPreferences.Editor edit;
	public ObtenerTiempoOkHttp(Context c, Activity ac) {
		context = c;
		activity = ac;
        config = new Settings(context);
        prefs = config.getPrefsPrivate();
        edit = prefs.edit();
	}
	
	public void obtener(OnResponse listener) {
    Thread checkokhttp = new Thread(new Runnable() {
        @Override
        public void run() {
            String URLServer = "https://app.netfreemexico.com:8080/checkuser.php";
            OkHttpClient client = new OkHttpClient();

            JSONObject jsonParam = new JSONObject();
			try {
				jsonParam.put("user", Utils.gettoken(context));
			} catch (JSONException e) {
				
			}
            RequestBody requestBody = RequestBody.create(jsonParam.toString(), MediaType.parse("application/json;charset=UTF-8"));

            Request request = new Request.Builder()
                .url(URLServer)
                .post(requestBody)
                .addHeader("Content-Type", "application/json;charset=UTF-8")
                .addHeader("Accept", "application/json")
                .build();

            try (Response response = client.newCall(request).execute()) {
                if (response.isSuccessful()) {
                    String resultFinal = response.body().string().replace("\"", "");
                    if (resultFinal.contains("does not match")) {
						edit.putBoolean(Settings.ACTIVE_USER, false);
                        edit.apply();
                        activity.runOnUiThread(new Runnable() {
                            @Override
                            public void run() {
                                listener.onNotActive("Usuario no activado, debes mirar un anuncio para activarlo");
                                listener.onError("usuario no activado");
                            }
                        });
                        
                        return;
                    } else {
                        edit.putBoolean(Settings.ACTIVE_USER, true);
                        edit.apply();
                    }
                    if (resultFinal.equals("not exist")) {
                        listener.onError("error al actualizar"); 
                        // hacer algo
                    } else {
                        activity.runOnUiThread(new Runnable() {
                            @Override
                            public void run() {
                                final String fecha = formatDate(resultFinal);
                                listener.onSuccess(getdias(resultFinal), fecha);
                            }
                        });        
                    }        
                } else {
                    activity.runOnUiThread(new Runnable() {
                        @Override
                        public void run() {
                            listener.onError("error al actualizar");        
				        	listener.onException(response.message());
                        }
                    });        
                    
                }
            } catch (IOException e) {
				activity.runOnUiThread(new Runnable() {
                    @Override
                    public void run() {
                        listener.onError("error al actualizar");        
	                	listener.onException(e.getMessage());
                    }
                });
            }
        }
    });
    checkokhttp.start();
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