package com.netfreemexico.netfreemx.util;

import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.content.Context;
import android.content.pm.PackageManager;
import android.annotation.SuppressLint;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import com.netfreemexico.sshservice.config.Settings;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;
import android.view.inputmethod.InputMethodManager;
import android.app.Activity;
import android.view.WindowManager;
import android.content.Intent;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import android.os.Build;
import com.netfreemexico.sshservice.NetFreeMXService;

public class Utils
{

    public static String CurrentSMSVersion = "00";
    @SuppressLint("NewApi")
    @SuppressWarnings("deprecation")
    public static void copyToClipboard(Context context, String text) throws Exception {
        int sdk = android.os.Build.VERSION.SDK_INT;

        if (sdk < android.os.Build.VERSION_CODES.HONEYCOMB) {
            android.text.ClipboardManager clipboard = (android.text.ClipboardManager) context
                .getSystemService(context.CLIPBOARD_SERVICE);
            clipboard.setText(text);
        }
        else {
            android.content.ClipboardManager clipboard = (android.content.ClipboardManager) context
                .getSystemService(context.CLIPBOARD_SERVICE);
            android.content.ClipData clip = android.content.ClipData
                .newPlainText(
                "Message", text);
            clipboard.setPrimaryClip(clip);
        }
    }
    
    public String VersionName(Context c) {
        PackageInfo pinfo = Utils.getAppInfo(c);
        String version_nome = "";
        int version_code = 0;
        String hearder_text = "";
        
        if (pinfo != null) {
            version_nome = pinfo.versionName;
            version_code = pinfo.versionCode;
            hearder_text = String.format("%s (%d)", version_nome, version_code);
        }
        return hearder_text;
    }

    public static PackageInfo getAppInfo(Context context){
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
        } catch (PackageManager.NameNotFoundException e) {
            throw new RuntimeException(e);
        }
    }

    public static String readFromAssets(Context context, String filename) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(context.getAssets().open(filename)));

        // do reading, usually loop until end of file reading
        StringBuilder sb = new StringBuilder();
        String mLine = reader.readLine();
        while (mLine != null) {
            sb.append(mLine + '\n'); // process line
            mLine = reader.readLine();
        }
        reader.close();
        return sb.toString();
    }

    public static void hideKeyboard(Activity activity) {
        InputMethodManager inputManager = (InputMethodManager) activity.getSystemService(Context.INPUT_METHOD_SERVICE);

        if (activity.getWindow().getAttributes().softInputMode != WindowManager.LayoutParams.SOFT_INPUT_STATE_HIDDEN) {
            if (activity.getCurrentFocus() != null)
                inputManager.hideSoftInputFromWindow(activity.getCurrentFocus().getWindowToken(),
                                                     0);
        }
    }

    public static void exitAll(Activity activity) {
        Intent stopTunnel = new Intent(NetFreeMXService.TUNNEL_SSH_STOP_SERVICE);
        LocalBroadcastManager.getInstance(activity)
            .sendBroadcast(stopTunnel);

        if (Build.VERSION.SDK_INT >= 16) {
            activity.finishAffinity();
        }

        System.exit(0);
    }
    
    public static boolean isNetworkAvailable(Context context) {
    ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService(Context.CONNECTIVITY_SERVICE);
    if (connectivityManager != null) {
        Network network = connectivityManager.getActiveNetwork();
        if (network != null) {
            NetworkCapabilities capabilities = connectivityManager.getNetworkCapabilities(network);
            if (capabilities != null) {
                boolean hasInternetCapability = capabilities.hasCapability(NetworkCapabilities.NET_CAPABILITY_INTERNET);
                if (hasInternetCapability) {
                    boolean isInternetConnected = capabilities.hasCapability(NetworkCapabilities.NET_CAPABILITY_VALIDATED);
                    if (isInternetConnected) {
                        return true;
                    }
                }
            }
        }
    }
    return false;
    }
    
    public static String gettoken (Context c) {
        return android.provider.Settings.Secure.getString(c.getContentResolver(),android.provider.Settings.Secure.ANDROID_ID);
    }
    
    public static int getbuild(Context c) throws IOException {
        try {
            PackageInfo info = c.getPackageManager().getPackageInfo(c.getPackageName(), 0);
            return info.versionCode;
        } catch (PackageManager.NameNotFoundException e) {
            throw new IOException("Package not found");
        }
    }
    
    public static String getusername(Context context) {
        Settings config = new Settings(context);
        SharedPreferences preferencias = config.getPrefsPrivate();
        return preferencias.getString(Settings.NOMBRE, "");
    }
    
    public static final String[] Operadores = {
  "claro",
  "movistar",
  "tigo",
  "entel",
  "personal",
  "digicel",
  "virgin mobile",
  "unefon",
  "at&t",
  "telcel",
  "nextel",
  "iusacell",
  "une",
  "avantel",
  "wom",
  "bitel",
  "movilnet",
  "digitel",
  "tuenti",
  "vivo",
  "oi",
  "tim",
  "vox",
  "cootel",
  "nuevatel"
};
    
    public static void OcultarTeclado(Context context, Activity ac) {
        InputMethodManager manager = (InputMethodManager)context.getSystemService(Context.INPUT_METHOD_SERVICE);
        if (manager.isActive()) {
            manager.hideSoftInputFromWindow(ac.getCurrentFocus().getWindowToken(), 0);
        }
    }

    public static final String goku =  "HANSEL";

}

