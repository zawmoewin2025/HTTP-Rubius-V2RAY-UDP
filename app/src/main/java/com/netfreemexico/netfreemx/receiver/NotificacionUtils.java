package com.netfreemexico.netfreemx.receiver;


import android.content.Context;
import android.content.SharedPreferences;
import android.net.NetworkCapabilities;
import android.net.Network;
import android.net.ConnectivityManager;
import android.widget.Toast;
import androidx.annotation.NonNull;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.messaging.FirebaseMessaging;
import com.netfreemexico.netfreemx.R;
import com.netfreemexico.sshservice.config.Settings;

public class NotificacionUtils {
	
	private Context context;
	private SharedPreferences prefs;
	private SharedPreferences.Editor edit;
    private Settings config;
	
	public NotificacionUtils(Context c) {
		this.context = c;
        config = new Settings(context);
		prefs = config.getPrefsPrivate();
		edit = prefs.edit();
		if (!usuariosuscrito()) {
			if (isNetworkAvailable(context)) {
				obtenertoken();
			}
		}
	}
	
	private boolean usuariosuscrito() {
		return prefs.getBoolean(Settings.REGISTRADOTOPIC, false);
	}
	
	private void setusuariosuscrito(boolean is) {
		edit.putBoolean(Settings.REGISTRADOTOPIC, is);
		edit.apply();
	}
	
	private void obtenertoken() {
        FirebaseMessaging.getInstance().getToken()
               .addOnCompleteListener(new OnCompleteListener<String>() {
            @Override
            public void onComplete(@NonNull Task<String> task) {
                if (task.isSuccessful()) {
                    edit.putString(Settings.TOKEN_FIREBASE, task.getResult());
                    edit.apply();        
                    suscribir();
                } else {
                    setusuariosuscrito(false);
                }
                String token = task.getResult();
        }
    });
    }
    
    private void suscribir() {
        FirebaseMessaging.getInstance().subscribeToTopic(context.getPackageName())
        .addOnCompleteListener(new OnCompleteListener<Void>() {
            @Override
            public void onComplete(@NonNull Task<Void> task) {
                if (task.isSuccessful()) {
                    setusuariosuscrito(true);
				
                    //Toast.makeText(context, "Suscrito", Toast.LENGTH_LONG).show();
                } else {
                    setusuariosuscrito(false);
                }
            }
        });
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
	
}