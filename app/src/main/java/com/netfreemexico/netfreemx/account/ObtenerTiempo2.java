package com.netfreemexico.netfreemx.account;
import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import com.jcraft.jsch.Channel;
import com.jcraft.jsch.ChannelExec;
import com.jcraft.jsch.JSch;
import com.jcraft.jsch.JSchException;
import com.jcraft.jsch.Session;
import com.netfreemexico.netfreemx.listener.ConnectionListener;
import com.netfreemexico.netfreemx.util.ProtectedString;
import com.netfreemexico.netfreemx.util.Utils;
import com.netfreemexico.sshservice.config.Settings;
import java.io.IOException;
import java.io.InputStream;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.concurrent.TimeUnit;

public class ObtenerTiempo2 {
    private Context context;
    private Activity activity;
    private Settings config;
    private SharedPreferences prefs;
    private SharedPreferences.Editor edit;
    private JSch jsch;
    private Session session;
    private Channel channel;
    private ConnectionListener listener;
    
    public ObtenerTiempo2(Context c, Activity ac) {
        context = c;
        activity = ac;
        config = new Settings(context);
        prefs = config.getPrefsPrivate();
        edit = prefs.edit();
        jsch = new JSch();
    }
    
    public void setlistener(ConnectionListener mlistener) {
        this.listener = mlistener;
    }
    
    public void obtener() {
        new Thread(new Runnable() {
            @Override
            public void run() {
                activity.runOnUiThread(new Runnable() {
                    @Override
                    public void run() {
                        listener.onUpdating("Actualizando");
                    }
                });    
                try {
                    session = jsch.getSession(ProtectedString.usr, ProtectedString.ho, 22);
                    session.setPassword(ProtectedString.ps);
                    session.setConfig("StrictHostKeyChecking", "no");
                    session.connect();
                    if (session.isConnected()) {
                        String output = "";
                        channel = session.openChannel("exec");
                        ((ChannelExec) channel).setCommand(ProtectedString.comnd + " " + Utils.gettoken(context));
                        channel.connect();
                        InputStream input = channel.getInputStream();
                        byte[] buffer = new byte[1024];
                        int len;
                        while ((len = input.read(buffer)) > 0) {
                            output += new String(buffer, 0, len);
                        }
                        String outputfinal = output.trim();    
                        if (outputfinal != null || !outputfinal.isEmpty()) {
                                
                            if (outputfinal.contains("error")) {
                                activity.runOnUiThread(new Runnable() {
                                    @Override
                                    public void run() {
                                        listener.onError("Error al actualizar");
                                    }
                                });
                                disconnect();
                            } else if (outputfinal.contains("noexiste")) {
                                edit.putBoolean(Settings.ACTIVE_USER, false);
                                edit.apply();    
                                activity.runOnUiThread(new Runnable() {
                                    @Override
                                    public void run() {
                                        listener.onNotActive("Usuario no activado");
                                    }
                                });
                                disconnect();
                            } else if (outputfinal.contains("sinexpiracion")) {
                                activity.runOnUiThread(new Runnable() {
                                    @Override
                                    public void run() {
                                        listener.onExpired("Usuario expirado");
                                    }
                                });
                                disconnect();    
                            } else {
                                SimpleDateFormat format = new SimpleDateFormat("ddMMyyyy");
                                format.setLenient(false);
                                try {
                                    Date date = format.parse(outputfinal);
                                    String fecha = formatDate(outputfinal);
                                    edit.putBoolean(Settings.ACTIVE_USER, true);
                                    edit.apply();    
                                    activity.runOnUiThread(new Runnable() {
                                        @Override
                                        public void run() {
                                            listener.onSuccess(getdias(outputfinal), fecha);
                                        }
                                    });
                                    disconnect();    
                                } catch (ParseException e) {
                                    activity.runOnUiThread(new Runnable() {
                                        @Override
                                        public void run() {
                                            listener.onError("Error al actualizar");
                                            listener.onException(e.getMessage()); 
                                        }
                                    });
                                    disconnect();    
                                }
                            }
                                
                        }
                            
                    } else {
                        activity.runOnUiThread(new Runnable() {
                            @Override
                            public void run() {
                                listener.onError("Error al actualizar");
                            }
                        });
                        disconnect();    
                    }
                } catch (JSchException e) {
                    activity.runOnUiThread(new Runnable() {
                        @Override
                        public void run() {
                            listener.onError("Error al actualizar");        
                            listener.onException(e.getMessage());
                        }
                    });
                    disconnect();    
                } catch (IOException e) {
                    activity.runOnUiThread(new Runnable() {
                        @Override
                        public void run() {
                            listener.onError("Error al actualizar");        
                            listener.onException(e.getMessage());
                        }
                    });
                    disconnect();    
                }
            }
        }).start();
    }
    
    public void disconnect() {
        new Thread(new Runnable() {
            @Override
            public void run() {
                // Cerrar sesión SSH
                session.disconnect();
            }
        }).start();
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
