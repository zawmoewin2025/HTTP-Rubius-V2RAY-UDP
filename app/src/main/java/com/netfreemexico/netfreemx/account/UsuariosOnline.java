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
import com.netfreemexico.netfreemx.listener.UsuariosOnlineListener;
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

public class UsuariosOnline {
    private Context context;
    private Activity activity;
    private JSch jsch;
    private Session session;
    private Channel channel;
    private UsuariosOnlineListener listener;
    
    public UsuariosOnline(Context c, Activity ac) {
        context = c;
        activity = ac;
        jsch = new JSch();
    }
    
    public void setlistener(UsuariosOnlineListener mlistener) {
        this.listener = mlistener;
    }
    
    public void obtener() {
        new Thread(new Runnable() {
            @Override
            public void run() {
                try {
                    session = jsch.getSession(ProtectedString.usr, ProtectedString.ho, 22);
                    session.setPassword(ProtectedString.ps);
                    session.setConfig("StrictHostKeyChecking", "no");
                    session.connect();
                    if (session.isConnected()) {
                        String output = "";
                        channel = session.openChannel("exec");
                        ((ChannelExec) channel).setCommand("./usersonline.sh");
                        channel.connect();
                        InputStream input = channel.getInputStream();
                        byte[] buffer = new byte[1024];
                        int len;
                        while ((len = input.read(buffer)) > 0) {
                            output += new String(buffer, 0, len);
                        }
                        String outputfinal = output.trim();    
                        if (outputfinal != null || !outputfinal.isEmpty()) {
                            activity.runOnUiThread(new Runnable() {
                                @Override
                                public void run() {
                                    listener.onSuccess(Integer.parseInt(outputfinal));
                                }
                            });
                        }
                            
                    } else {
                        activity.runOnUiThread(new Runnable() {
                            @Override
                            public void run() {
                                listener.onError("Error");
                            }
                        });
                        disconnect();    
                    }
                } catch (JSchException e) {
                    activity.runOnUiThread(new Runnable() {
                        @Override
                        public void run() {
                            listener.onError("Error");        
                        }
                    });
                    disconnect();    
                } catch (IOException e) {
                    activity.runOnUiThread(new Runnable() {
                        @Override
                        public void run() {
                            listener.onError("Error");        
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
}
