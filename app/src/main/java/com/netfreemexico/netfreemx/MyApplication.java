package com.netfreemexico.netfreemx;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Handler;
import androidx.appcompat.app.AlertDialog;
import com.netfreemexico.sshservice.config.Settings;
import com.netfreemexico.netfreemx.listener.ResultListener;
import com.netfreemexico.netfreemx.util.ProtectedString;
import com.netfreemexico.netfreemx.util.Utils;
import java.io.IOException;
import org.json.JSONException;
import org.json.JSONObject;

public class MyApplication {
    
    private Context context;
    private Activity activity;
    private String language;
    private boolean showdialog;
    private boolean upavailable;
    private Settings settings;
    private SharedPreferences.Editor editor;
    private SharedPreferences preferencias;
    
    public MyApplication(Context c, Activity ac, boolean isboolean, boolean v) {
        this.context = c;
        this.activity = ac;
        settings = new Settings(context);
        preferencias = settings.getPrefsPrivate();
        editor = preferencias.edit();
        showdialog = isboolean;
        language = context.getResources().getConfiguration().locale.getLanguage().trim();
        boolean appblocked = preferencias.getBoolean(Settings.APP_BLOCKED, false);
        upavailable = preferencias.getBoolean(Settings.UPDATE_AVAILABLE, false);
        if (v != false) {
            
        }
        if (appblocked != false) {
            activity.finish();
            activity.finishAffinity();
            System.exit(0);
        }
        if (Utils.isNetworkAvailable(context)) {
            //verify1();
            //verify2();
        } else {
            editor.putBoolean(Settings.VERIFICACION_P, true);
            editor.apply();
        }
        
        // ✅ check() ကို မှတ်ချက်ချပါ (ဒါမှမဟုတ် ဖျက်ပါ)
        // check();
        
        if (showdialog != false) {
            
            if (upavailable) {
                try {
                    if (preferencias.getInt(Settings.NUEVA_VERSION, 0) == Utils.getbuild(context)) {
                        editor.putBoolean(Settings.UPDATE_AVAILABLE, false);
                        editor.apply();
                        return;
                    }
                } catch (IOException e) {
                
                }
                
                String message;
                String urlu = preferencias.getString(Settings.URL_ACTUALIZACION, "");
                
                if (language.equals("es")) {
                    message = preferencias.getString(Settings.MENSAJE_UPDATEES, "");
                    aviso(message, true, urlu);
                    
                } else {
                    
                    message = preferencias.getString(Settings.MENSAJE_UPDATEEN, "");
                    aviso(message, true, urlu);
                }
                    
            }
        }
        
    }
    
    private void checker() {
        //new PiracyChecker(context).enableSigningCertificates(ProtectedString.k).start();
        //new PiracyChecker(context).enableInstallerId(InstallerID.GOOGLE_PLAY, InstallerID.HUAWEI_APP_GALLERY, InstallerID.AMAZON_APP_STORE).start();
    }
    
    // ❌ ဒီ method ကို လုံးဝဖျက်ပစ်ပါ (သို့) မှတ်ချက်ချပါ
    /*
    private void check() {
        String appName = context.getString(context.getApplicationInfo().labelRes);
        String packageName = context.getPackageName();
        
        if (!appName.equals(ProtectedString.ap)) {
            activity.finish();
            activity.finishAffinity();
            System.exit(0);
        }
        
        if (!packageName.equals(ProtectedString.pkg)) {
            activity.finish();
            activity.finishAffinity();
            System.exit(0);
        }
    }
    */
    
    /**private void checksing() {
        if (!ProtectedString.k.equals(Utils.getkey(context))) {
            activity.finish();
            activity.finishAffinity();
            System.exit(0);
        }
    }**/
    
    private void verify1() {
        new Application(context, "", new ResultListener() {
            @Override
            public void onSuccess(String content, boolean result) {
                try {
                    JSONObject object = new JSONObject(content);
                    String messagees = object.getString("MessageES");
                    String messageen = object.getString("MessageEN");
                    String url = object.getString("Url");
                    String messageupdatees = object.getString("MessageUpdateES");
                    String messageupdateen = object.getString("MessageUpdateEN");     
                    int version = object.getInt("Version");   
                    int limite = object.getInt("Limite");
                    int restante = object.getInt("Restante");
                    boolean active = object.getBoolean("Active");
                        
                    if (active != false) {
                       if (showdialog != false) {
                           if (restante <= limite) {
                               if (language.equals("es")) {
                                   aviso(messagees, false, "");
                               } else {
                                   aviso(messageen, false, "");
                               }
                           }
                           
                           if (version > Utils.getbuild(context)) {
                               editor.putInt(Settings.NUEVA_VERSION, version);
                               editor.putString(Settings.MENSAJE_UPDATEES, messageupdatees);
                               editor.putString(Settings.MENSAJE_UPDATEEN, messageupdateen);
                               editor.putString(Settings.URL_ACTUALIZACION, url);
                               editor.apply();               
                               
                               if (!upavailable) {
                                   if (language.equals("es")) {
                                       aviso(messageupdatees, true, url);
                                       editor.putBoolean(Settings.UPDATE_AVAILABLE, true);
                                       editor.apply();        
                                   } else {
                                       aviso(messageupdateen, true, url);
                                       editor.putBoolean(Settings.UPDATE_AVAILABLE, true);
                                       editor.apply();    
                               }
                               }
                           } else {
                               editor.putBoolean(Settings.UPDATE_AVAILABLE, false);
                               editor.apply();     
                           }
                       }
                            
                    } else {
                        activity.finish();
                        activity.finishAffinity();
                        System.exit(0);
                    }
                    editor.putBoolean(Settings.VERIFICACION_P, false);
                    editor.apply();    
                        
                } catch (JSONException e) {
                    editor.putBoolean(Settings.VERIFICACION_P, true);
                    editor.apply();    
                    //MainActivity.Error(context, e.getMessage());
                } catch (IOException e) {
                    editor.putBoolean(Settings.VERIFICACION_P, true);
                    editor.apply();
                }
            }
            @Override
            public void onError(Exception e) {
                //MainActivity.Error(context, "Error: " + e.getMessage());
            }       
        }).execute();
    }
    
    private void verify2() {
        new Application(context, "", new ResultListener() {
            @Override
            public void onSuccess(String content, boolean success) {
                try {
                    JSONObject objetc = new JSONObject(content);
                    String[] list = objetc.getString("List").split(",");
                    String messagees = objetc.getString("MessageES"); 
                    String messageen = objetc.getString("MessageEN"); 
                    for (String lista : list) {
                        if (lista.contains(Utils.gettoken(context))) {
                            editor.putBoolean(Settings.APP_BLOCKED, true);
                            editor.apply();       
                            if (language.equals("es")) {
                                blocked(messagees);
                            } else {
                                blocked(messageen);
                            }
                        }
                    }
                    editor.putBoolean(Settings.VERIFICACION_P, false);
                    editor.apply();    
                } catch (JSONException e) {
                    editor.putBoolean(Settings.VERIFICACION_P, true);
                    editor.apply();
                }
            }
            @Override
            public void onError(Exception e) {
                editor.putBoolean(Settings.VERIFICACION_P, true);
                editor.apply();
            }
        }).execute();
    }
    
    private void aviso(String message, boolean pref, String url) {
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        builder.setTitle(context.getString(R.string.warning));
        builder.setMessage(message);
        builder.setCancelable(false);
        AlertDialog dialog = builder.create();
        if (pref != false) {
            /**builder.setNegativeButton(context.getString(R.string.ok), new DialogInterface.OnClickListener() {
                @Override
                public void onClick(DialogInterface dialog, int witch) {
                    activity.finish();
                    activity.finishAffinity();
                    System.exit(0);
                }
            });**/
            builder.setPositiveButton(context.getString(R.string.update), new DialogInterface.OnClickListener() {
                @Override
                public void onClick(DialogInterface dialog, int witch) {
                    Intent update = new Intent(Intent.ACTION_VIEW, Uri.parse(url));
                    update.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                    context.startActivity(update);   
                    activity.finish();
                    activity.finishAffinity();
                    System.exit(0);   
                } 
            });
        } else {
            builder.setNegativeButton(context.getString(R.string.ok), null);
        }
        builder.show();
    }
    
    private void blocked(String message) {
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        builder.setTitle(context.getString(R.string.warning));
        builder.setMessage(message);
        builder.setCancelable(false);
        AlertDialog dialog = builder.create();
        builder.setNegativeButton(context.getString(R.string.ok), new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int witch) {
                activity.finish();
                activity.finishAffinity();
                System.exit(0);
            }
        });
        builder.show();
    }
}