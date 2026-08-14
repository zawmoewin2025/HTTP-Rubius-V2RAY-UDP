package com.netfreemexico.netfreemx.receiver;

import android.content.SharedPreferences;
import androidx.annotation.NonNull;
import com.google.firebase.messaging.FirebaseMessagingService;
import com.google.firebase.messaging.RemoteMessage;
import android.annotation.SuppressLint;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.graphics.drawable.Icon;
import android.media.Ringtone;
import android.media.RingtoneManager;
import android.net.Uri;
import android.os.Build;
import android.os.IBinder;
import android.os.Vibrator;
import android.util.Log;
import android.widget.Toast;
import androidx.core.content.ContextCompat;
import com.netfreemexico.netfreemx.LauncherActivity;
import com.netfreemexico.netfreemx.R;
import androidx.core.app.NotificationCompat;
import androidx.core.app.NotificationManagerCompat;
import com.google.firebase.messaging.RemoteMessage;
import com.bumptech.glide.Glide;
import com.netfreemexico.netfreemx.account.ActualizarToken;
import com.netfreemexico.sshservice.config.Settings;
import com.netfreemexico.netfreemx.listener.OnResponseListener;
import com.netfreemexico.netfreemx.util.Utils;
import java.util.HashMap;
import java.util.Map;

public class NotificationReceiver extends FirebaseMessagingService {
    NotificationManager mNotificationManager;
    private String titulo = "";
    private String mensaje = "";
    private String tipo = "";
    private String imagenm = "";
    private String imageng = "";
    private String color = "";
    private String urla = "";
    private String accionnombre = "";
    private String accionurl = "";
    private int notification_id;
    private String usuario;
    private String language;
    private String ntlanguage;
    private Settings config;
    private boolean ispresed;

    @Override
    public void onMessageReceived(RemoteMessage remoteMessage) {
        super.onMessageReceived(remoteMessage);
        if (remoteMessage != null) {
            config = new Settings(this);
            if (remoteMessage.getData().size() > 0) {
                titulo = remoteMessage.getData().get("titulo");
                mensaje = remoteMessage.getData().get("mensaje");
                tipo = remoteMessage.getData().get("tipo");
                imagenm = remoteMessage.getData().get("imagenm");
                imageng = remoteMessage.getData().get("imageng");
                color = remoteMessage.getData().get("color");
                urla = remoteMessage.getData().get("urlactualizacion");
                accionnombre = remoteMessage.getData().get("nombreaccion");
                accionurl = remoteMessage.getData().get("urlaccion");
                String nid = remoteMessage.getData().get("id_notification");
                ntlanguage = remoteMessage.getData().get("idioma");
                notification_id = Integer.parseInt(nid);
                ispresed = Boolean.parseBoolean(remoteMessage.getData().get("ispresed"));
                usuario = Utils.getusername(this);
                language = getResources().getConfiguration().locale.getLanguage();

                switch (tipo) {
                    case "normal":
                        if (language.equals("es")) {
                            if (ntlanguage.equals("es")) {
                                Notificacion(titulo, mensaje, color);
                            }
                        } else {
                            Notificacion(titulo, mensaje, color);
                        }
                        
                        break;

                    case "actualizacion":
                        if (language.equals("es")) {
                            if (ntlanguage.equals("es")) {
                                NotificacionActualizacion(titulo, mensaje, urla, color);
                            }
                        } else {
                            NotificacionActualizacion(titulo, mensaje, urla, color);
                        }
                        break;

                    case "imagenmediana":
                        if (language.equals("es")) {
                            if (ntlanguage.equals("es")) {
                                NotificacionImagenMediana(titulo, mensaje, imagenm, color);
                            }
                        } else {
                            NotificacionImagenMediana(titulo, mensaje, imagenm, color);
                        }
                        break;

                    case "imagengrande":
                        if (language.equals("es")) {
                            if (ntlanguage.equals("es")) {
                                NotificacionImagenGrande(titulo, mensaje, imageng, color);
                            }
                        } else {
                            NotificacionImagenGrande(titulo, mensaje, imageng, color);
                        }
                        break;

                    case "imagenmedianaygrande":
                        if (language.equals("es")) {
                            if (ntlanguage.equals("es")) {
                                NotificacionIconoyImagenGrande(titulo, mensaje, imageng, imagenm, color);
                            }
                        } else {
                            NotificacionIconoyImagenGrande(titulo, mensaje, imageng, imagenm, color);
                        }
                        break;

                    case "accionpersonalizada":
                        if (language.equals("es")) {
                            if (ntlanguage.equals("es")) {
                                NotificacionAccion(titulo, mensaje, accionurl, color, accionnombre);
                            }
                        } else {
                            NotificacionAccion(titulo, mensaje, accionurl, color, accionnombre);
                        }
                        break;
                }
            }
        }
    }

    private void Notificacion(String title, String body, String color) {
        NotificationCompat.Builder builder = new NotificationCompat.Builder(this, "normal");

        NotificationCompat.BigTextStyle style = new NotificationCompat.BigTextStyle();
        style.bigText(body);
        // style.setSummaryText("new");
        
        if (title.contains("usuario")) {
            title = title.replace("usuario", usuario);
        }

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
            builder.setSmallIcon(R.drawable.ic_notificacion);
        } else {
            builder.setSmallIcon(R.drawable.ic_notificacion);
        }

        if (!color.isEmpty()) {
            builder.setColor(Color.parseColor(color));
        } else {
            builder.setColor(Color.parseColor("#09c500"));
        }

        Intent intentHome = new Intent(this, LauncherActivity.class);
        PendingIntent pendingIntentHome =
                PendingIntent.getActivity(
                        this,
                        1,
                        intentHome,
                        PendingIntent.FLAG_IMMUTABLE | PendingIntent.FLAG_UPDATE_CURRENT);
        
        if (ispresed != false) {
            builder.setContentIntent(pendingIntentHome);
        }

        builder.setContentTitle(title);
        builder.setContentText(body);
        builder.setAutoCancel(true);
        builder.setPriority(Notification.PRIORITY_MAX);
        builder.setStyle(style);

        mNotificationManager =
                (NotificationManager)
                        getApplicationContext().getSystemService(Context.NOTIFICATION_SERVICE);

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            String channel_id = "normal";

            NotificationChannel channel =
                    new NotificationChannel(
                            channel_id, "notificacion_normal", NotificationManager.IMPORTANCE_MAX);
            mNotificationManager.createNotificationChannel(channel);
            builder.setChannelId(channel_id);
        }

        mNotificationManager.notify(notification_id, builder.build());
    }

    private void NotificacionActualizacion(String title, String body, String url, String color) {
        NotificationCompat.Builder builder = new NotificationCompat.Builder(this, "actualizacion");

        NotificationCompat.BigTextStyle style = new NotificationCompat.BigTextStyle();
        style.bigText(body);
        // style.setSummaryText(title);
        if (title.contains("usuario")) {
            title = title.replace("usuario", usuario);
        }

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
            builder.setSmallIcon(R.drawable.ic_notificacion);
        } else {
            builder.setSmallIcon(R.drawable.ic_notificacion);
        }

        if (!color.isEmpty()) {
            builder.setColor(Color.parseColor(color));
        } else {
            builder.setColor(Color.parseColor("#09c500"));
        }

        Intent intentHome = new Intent(this, LauncherActivity.class);
        PendingIntent pendingIntentHome =
                PendingIntent.getActivity(
                        this,
                        1,
                        intentHome,
                        PendingIntent.FLAG_IMMUTABLE | PendingIntent.FLAG_UPDATE_CURRENT);

        Intent actualizar = new Intent(Intent.ACTION_VIEW);
        actualizar.setData(Uri.parse(url));
        PendingIntent openPlayStore =
                PendingIntent.getActivity(this, 0, actualizar, PendingIntent.FLAG_IMMUTABLE);
        
        if (ispresed != false) {
            builder.setContentIntent(pendingIntentHome);
        }

        builder.setContentTitle(title);
        builder.setContentText(body);
        builder.setAutoCancel(true);
        builder.setPriority(Notification.PRIORITY_MAX);
        builder.addAction(R.drawable.ic_notificacion, "Actualizar", openPlayStore);
        builder.setStyle(style);

        mNotificationManager =
                (NotificationManager)
                        getApplicationContext().getSystemService(Context.NOTIFICATION_SERVICE);

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            String channel_id = "actualizacion";

            NotificationChannel channel =
                    new NotificationChannel(
                            channel_id,
                            "notificacion_actualizacion",
                            NotificationManager.IMPORTANCE_MAX);
            mNotificationManager.createNotificationChannel(channel);
            builder.setChannelId(channel_id);
        }

        mNotificationManager.notify(notification_id, builder.build());
    }

    private void NotificacionAccion(
            String title, String body, String url, String color, String name) {
        NotificationCompat.Builder builder = new NotificationCompat.Builder(this, "actualizacion");

        NotificationCompat.BigTextStyle style = new NotificationCompat.BigTextStyle();
        style.bigText(body);
        // style.setSummaryText(title);
        if (title.contains("usuario")) {
            title = title.replace("usuario", usuario);
        }

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
            builder.setSmallIcon(R.drawable.ic_notificacion);
        } else {
            builder.setSmallIcon(R.drawable.ic_notificacion);
        }

        if (!color.isEmpty()) {
            builder.setColor(Color.parseColor(color));
        } else {
            builder.setColor(Color.parseColor("#09c500"));
        }

        Intent intentHome = new Intent(this, LauncherActivity.class);
        PendingIntent pendingIntentHome =
                PendingIntent.getActivity(
                        this,
                        1,
                        intentHome,
                        PendingIntent.FLAG_IMMUTABLE | PendingIntent.FLAG_UPDATE_CURRENT);

        Intent actualizar = new Intent(Intent.ACTION_VIEW);
        actualizar.setData(Uri.parse(url));
        PendingIntent openPlayStore =
                PendingIntent.getActivity(this, 0, actualizar, PendingIntent.FLAG_IMMUTABLE);
        
        if (ispresed != false) {
            builder.setContentIntent(pendingIntentHome);
        }

        builder.setContentTitle(title);
        builder.setContentText(body);
        builder.setAutoCancel(true);
        builder.setPriority(Notification.PRIORITY_MAX);
        builder.addAction(R.drawable.ic_notificacion, name, openPlayStore);
        builder.setStyle(style);

        mNotificationManager =
                (NotificationManager)
                        getApplicationContext().getSystemService(Context.NOTIFICATION_SERVICE);

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            String channel_id = "actualizacion";

            NotificationChannel channel =
                    new NotificationChannel(
                            channel_id,
                            "notificacion_actualizacion",
                            NotificationManager.IMPORTANCE_MAX);
            mNotificationManager.createNotificationChannel(channel);
            builder.setChannelId(channel_id);
        }

        mNotificationManager.notify(notification_id, builder.build());
    }

    private void NotificacionImagenMediana(String title, String body, String IconoG, String color) {
        try {
            NotificationCompat.Builder builder =
                    new NotificationCompat.Builder(this, "iconogrande");

            NotificationCompat.BigTextStyle style = new NotificationCompat.BigTextStyle();
            style.bigText(body);
            // style.setSummaryText("new");
            if (title.contains("usuario")) {
                title = title.replace("usuario", usuario);
            }
            
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
                builder.setLargeIcon(
                        Glide.with(NotificationReceiver.this)
                                .asBitmap()
                                .load(IconoG)
                                .submit()
                                .get());
                builder.setSmallIcon(R.drawable.ic_notificacion);
            } else {
                builder.setLargeIcon(
                        Glide.with(NotificationReceiver.this)
                                .asBitmap()
                                .load(IconoG)
                                .submit()
                                .get());
                builder.setSmallIcon(R.drawable.ic_notificacion);
            }

            if (!color.isEmpty()) {
                builder.setColor(Color.parseColor(color));
            } else {
                builder.setColor(Color.parseColor("#09c500"));
            }

            Intent intentHome = new Intent(this, LauncherActivity.class);
            PendingIntent pendingIntentHome =
                    PendingIntent.getActivity(
                            this,
                            1,
                            intentHome,
                            PendingIntent.FLAG_IMMUTABLE | PendingIntent.FLAG_UPDATE_CURRENT);
            
            if (ispresed != false) {
                builder.setContentIntent(pendingIntentHome);
            }

            builder.setContentTitle(title);
            builder.setContentText(body);
            builder.setAutoCancel(true);
            builder.setPriority(Notification.PRIORITY_MAX);
            builder.setStyle(style);

            mNotificationManager =
                    (NotificationManager)
                            getApplicationContext().getSystemService(Context.NOTIFICATION_SERVICE);

            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                String channel_id = "iconogrande";

                NotificationChannel channel =
                        new NotificationChannel(
                                channel_id,
                                "notificacion_iconogrande",
                                NotificationManager.IMPORTANCE_MAX);
                mNotificationManager.createNotificationChannel(channel);
                builder.setChannelId(channel_id);
            }

            mNotificationManager.notify(notification_id, builder.build());

        } catch (Exception e) {

        }
    }

    private void NotificacionImagenGrande(String title, String body, String ImagenG, String color) {
        try {
            NotificationCompat.Builder builder =
                    new NotificationCompat.Builder(this, "imagengrande");

            // NotificationCompat.BigTextStyle style1 = new NotificationCompat.BigTextStyle();
            // style1.bigText(body);
            // style1.setSummaryText("new");

            NotificationCompat.BigPictureStyle style = new NotificationCompat.BigPictureStyle();
            style.setBigContentTitle(title);
            style.setSummaryText(body);
            style.bigPicture(
                    Glide.with(NotificationReceiver.this).asBitmap().load(ImagenG).submit().get());
            
            if (title.contains("usuario")) {
                title = title.replace("usuario", usuario);
            }
            
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
                builder.setSmallIcon(R.drawable.ic_notificacion);
            } else {
                builder.setSmallIcon(R.drawable.ic_notificacion);
            }

            if (!color.isEmpty()) {
                builder.setColor(Color.parseColor(color));
            } else {
                builder.setColor(Color.parseColor("#09c500"));
            }

            Intent intentHome = new Intent(this, LauncherActivity.class);
            PendingIntent pendingIntentHome =
                    PendingIntent.getActivity(
                            this,
                            1,
                            intentHome,
                            PendingIntent.FLAG_IMMUTABLE | PendingIntent.FLAG_UPDATE_CURRENT);
            
            if (ispresed != false) {
                builder.setContentIntent(pendingIntentHome);
            }

            builder.setContentTitle(title);
            builder.setContentText(body);
            builder.setAutoCancel(true);
            builder.setPriority(Notification.PRIORITY_MAX);
            builder.setStyle(style);

            mNotificationManager =
                    (NotificationManager)
                            getApplicationContext().getSystemService(Context.NOTIFICATION_SERVICE);

            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                String channel_id = "imagengrande";

                NotificationChannel channel =
                        new NotificationChannel(
                                channel_id,
                                "notificacion_imagengrande",
                                NotificationManager.IMPORTANCE_MAX);
                mNotificationManager.createNotificationChannel(channel);
                builder.setChannelId(channel_id);
            }

            mNotificationManager.notify(notification_id, builder.build());

        } catch (Exception e) {

        }
    }

    private void NotificacionIconoyImagenGrande(
            String title, String body, String ImagenG, String IconoG, String color) {
        try {
            NotificationCompat.Builder builder =
                    new NotificationCompat.Builder(this, "iconoyimagengrande");

            // NotificationCompat.BigTextStyle style1 = new NotificationCompat.BigTextStyle();
            // style1.bigText(body);
            // style.setSummaryText("new");

            NotificationCompat.BigPictureStyle style = new NotificationCompat.BigPictureStyle();
            style.setBigContentTitle(title);
            style.setSummaryText(body);
            style.bigPicture(
                    Glide.with(NotificationReceiver.this).asBitmap().load(ImagenG).submit().get());
            
            if (title.contains("usuario")) {
                title = title.replace("usuario", usuario);
            }
            
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
                builder.setLargeIcon(
                        Glide.with(NotificationReceiver.this)
                                .asBitmap()
                                .load(IconoG)
                                .submit()
                                .get());
                builder.setSmallIcon(R.drawable.ic_notificacion);
            } else {
                builder.setLargeIcon(
                        Glide.with(NotificationReceiver.this)
                                .asBitmap()
                                .load(IconoG)
                                .submit()
                                .get());
                builder.setSmallIcon(R.drawable.ic_notificacion);
            }

            if (!color.isEmpty()) {
                builder.setColor(Color.parseColor(color));
            } else {
                builder.setColor(Color.parseColor("#09c500"));
            }

            Intent intentHome = new Intent(this, LauncherActivity.class);
            PendingIntent pendingIntentHome =
                    PendingIntent.getActivity(
                            this,
                            1,
                            intentHome,
                            PendingIntent.FLAG_IMMUTABLE | PendingIntent.FLAG_UPDATE_CURRENT);

            if (ispresed != false) {
                builder.setContentIntent(pendingIntentHome);
            }
            
            builder.setContentTitle(title);
            builder.setContentText(body);
            builder.setAutoCancel(true);
            builder.setPriority(Notification.PRIORITY_MAX);
            builder.setStyle(style);

            mNotificationManager =
                    (NotificationManager)
                            getApplicationContext().getSystemService(Context.NOTIFICATION_SERVICE);

            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                String channel_id = "iconoyimagengrande";

                NotificationChannel channel =
                        new NotificationChannel(
                                channel_id,
                                "notificacion_iconoyimagengrande",
                                NotificationManager.IMPORTANCE_MAX);
                mNotificationManager.createNotificationChannel(channel);
                builder.setChannelId(channel_id);
            }

            mNotificationManager.notify(notification_id, builder.build());

        } catch (Exception e) {

        }
    }

    @Override
    public void onNewToken(@NonNull String token) {
        Settings config = new Settings(this);
        SharedPreferences.Editor editor = config.getPrefsPrivate().edit();
        editor.putString(Settings.TOKEN_FIREBASE, token);
        editor.apply();
        String correo = config.getPrivString(Settings.CORREO_ELECTRONICO);
        ActualizarToken updatetoken = new ActualizarToken(this);
        updatetoken.actualizar(correo, token, new OnResponseListener() {
            @Override
            public void onSuccess(String result){
                
            }
            @Override
            public void onError(String error) {
                
            }
        });
        super.onNewToken(token);
    }
}
