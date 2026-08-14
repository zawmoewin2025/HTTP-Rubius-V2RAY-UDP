package com.netfreemexico.netfreemx.account;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.ImageFormat;
import android.net.Uri;
import android.util.Base64;
import com.hbisoft.pickit.PickiT;
import com.hbisoft.pickit.PickiTCallbacks;
import com.netfreemexico.netfreemx.listener.OnUpdateImageListener;
import com.netfreemexico.sshservice.config.Settings;
import es.dmoral.toasty.Toasty;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import org.json.JSONException;
import org.json.JSONObject;
public class ActualizarImagen {
    
    private Context context;
    private Activity activity;
    private OnUpdateImageListener listener;
    private Settings config;
    private SharedPreferences prefs;
    private SharedPreferences.Editor edit;
    private String mail;
    
    public ActualizarImagen(Context c, Activity ac) {
        context = c;
        activity = ac;
        config = new Settings(context);
        prefs = config.getPrefsPrivate();
        edit = prefs.edit();
        mail = prefs.getString(Settings.CORREO_ELECTRONICO, "");
    }
    
    public void setlistener(OnUpdateImageListener imagelistener) {
        this.listener = imagelistener;
    }
    
    public void actualizar(String path) {
        new Thread(new Runnable() {
            @Override
            public void run() {
                try {
                    int posicion = mail.indexOf("@"); //Obtenemos la posición del símbolo "@"
                    String mailname = mail.substring(0, posicion) + "."; //Obtenemos la subcadena desde el inicio hasta la posición del símbolo "@"
    
                    File imagefile = new File(path);
                    InputStream inputstream = new FileInputStream(path);   
                    Bitmap bitmap = BitmapFactory.decodeStream(inputstream);
                    if (bitmap == null) {
                        activity.runOnUiThread(new Runnable() {
                            @Override
                            public void run() {
                                listener.onError("Ocurrio un error, intenta nuevamente");
                            }
                        });
                    }
                        
                    ByteArrayOutputStream byteoutput = new ByteArrayOutputStream();    
                    String extension = getFileExtension(path);    
                    int imageFormat;
                    if (extension.equalsIgnoreCase("jpg") || extension.equalsIgnoreCase("jpeg")) {
                        imageFormat = ImageFormat.JPEG;
                    } else {
                        imageFormat = 3;
                    }
                    if (imageFormat == ImageFormat.JPEG) {
                        bitmap.compress(Bitmap.CompressFormat.JPEG, 100, byteoutput);
                    } else {
                        bitmap.compress(Bitmap.CompressFormat.PNG, 100, byteoutput);
                    }
                    byte[] imagebyte = byteoutput.toByteArray();
                    int socketTimeout = 10000;
                        
                    OkHttpClient client = new OkHttpClient();
                        
                    RequestBody requestbody = new MultipartBody.Builder()
                            .setType(MultipartBody.FORM)
                            .addFormDataPart("correo", mail)
                            .addFormDataPart("nombre", mailname + getFileExtension(path))
                            .addFormDataPart("image", "image" + getFileExtension(path), RequestBody.create(MediaType.parse("image/*"), imagebyte))
                            .build();
                    Request request = new Request.Builder()
                            .url("https://app.netfreemexico.com:8080/uploadimage.php")
                            .post(requestbody)
                            .build();
                        
                    client.newCall(request).enqueue(new Callback() {
                        @Override
                        public void onFailure(Call call, IOException e) {
                            activity.runOnUiThread(new Runnable() {
                                @Override
                                public void run() {
                                    listener.onError(e.getMessage());
                                }
                            });
                        }
                        @Override
                        public void onResponse(Call call, Response response) {
                            try {
                                String responsebody = response.body().string();        
                                if (response.isSuccessful()) {
                                    
                                    JSONObject respuesta = new JSONObject(responsebody);
                                    boolean issuccess = respuesta.getBoolean("success");
                                    String mensaje = respuesta.getString("message");
                                            
                                    if (issuccess != false) {
                                       String imageurl = respuesta.getString("imagen_url");
                                       saveurl(imageurl);
                                       activity.runOnUiThread(new Runnable() {
                                           @Override
                                           public void run() {
                                               listener.onSuccess(mensaje, imageurl);
                                           }
                                       });
                                    } else {
                                        activity.runOnUiThread(new Runnable() {
                                            @Override
                                            public void run() {
                                                listener.onError(mensaje);
                                            }
                                        });
                                    }
                                            
                                } else {
                                    activity.runOnUiThread(new Runnable() {
                                        @Override
                                        public void run() {
                                            listener.onError(response.message());
                                        }
                                    });
                                }
                            
                                response.close();
                                
                           } catch (JSONException e) {
                               activity.runOnUiThread(new Runnable() {
                                    @Override
                                    public void run() {
                                        listener.onError(e.getMessage());
                                    }
                                });
                           } catch (IOException e)  {
                               activity.runOnUiThread(new Runnable() {
                                    @Override
                                    public void run() {
                                        listener.onError(e.getMessage());
                                    }
                                });
                           }
                        }                        
                    });
                } catch (IOException e) {
                    activity.runOnUiThread(new Runnable() {
                        @Override
                        public void run() {
                            listener.onError(e.getMessage());
                        }
                    });
                }
            }
        }).start();
    }
    
    public static String getFileExtension(String path) {
        String extension = "";
        int i = path.lastIndexOf('.');
        if (i > 0 &&  i < path.length() - 1) {
            extension = path.substring(i + 1).toLowerCase();
        }
        return extension;
    }
    
    private void saveurl(String url) {
        edit.putString(Settings.IMAGEN_URL, url);
        edit.apply();
    }
}
