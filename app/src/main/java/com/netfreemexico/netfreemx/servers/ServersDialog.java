package com.netfreemexico.netfreemx.servers;
import static com.netfreemexico.netfreemx.util.Utils.gettoken;
import static com.netfreemexico.netfreemx.util.Utils.goku;
import static com.netfreemexico.sshservice.NetFreeMXCore.pth2;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;
import com.google.android.material.textfield.TextInputEditText;
import com.netfreemexico.netfreemx.status.ListAdapter;
import com.netfreemexico.netfreemx.util.AESCrypt;
import com.netfreemexico.netfreemx.util.ConfigUtil;
import es.dmoral.toasty.Toasty;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.Reader;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import com.netfreemexico.netfreemx.R;
import android.widget.LinearLayout;

public class ServersDialog {
    private Activity activity;
    private Context context;
    private ConfigUtil config;
    TextInputEditText sName,sFlag,sHost,sPort,sslPort,rHost,rPort,user,pass,sinfo,pub,ns,dns,cPayload,sni,sPais;
    CheckBox drc,usessh,usessl,usesslpayload,slwd;
    private OnEditedListener listener;
    private OnDeletedListener dellistener;
    private boolean isSSL;
	
	private boolean isSSH;
	private boolean isSSLPayload, slw, drct, drcth;
    private AlertDialog dialog2;

	private LinearLayout payloadL;

	private LinearLayout sniL;
	private int posice;
	private LinearLayout dnsLayout;
    
    
    public ServersDialog(Context c, Activity ac) {
        context = c;
        activity = ac;
        config = new ConfigUtil(context);
    }
    
    public void eliminar(int posicion) {
        AlertDialog.Builder dialogbuilder = new AlertDialog.Builder(context);
        dialogbuilder.setCancelable(false);
        dialogbuilder.setTitle("Deseas eliminar el servidor?");
        dialogbuilder.setPositiveButton("Eliminar", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int is) {
                dialog2.dismiss();    
                try {
                    JSONObject principal = config.getJSONConfig();
                    JSONArray array = principal.getJSONArray("Servers");    
                    array.remove(posicion);
                    savedeletedjson(principal.toString(), posicion);
                } catch (Exception e) {
                }
            }
        });
        dialogbuilder.setNegativeButton("Cancelar", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int is) {
                dialog2.dismiss();
                dellistener.onCancel();    
            }
        });
        dialog2 = dialogbuilder.create();
        dialog2.show();
    }
    
    public void loadedit(int position) {
        try {
            JSONObject principal = config.getJSONConfig();
            JSONArray array = principal.getJSONArray("Servers");
            JSONObject json = array.getJSONObject(position);
            
            AlertDialog.Builder builder = new AlertDialog.Builder(context, R.style.AlertDialogTheme);
            AlertDialog dialog;
            builder.setCancelable(false);
            
            View v = LayoutInflater.from(context).inflate(R.layout.custom_server, null);
    		sName = v.findViewById(R.id.sName);
    		sFlag = v.findViewById(R.id.sFlag);
	    	sHost = v.findViewById(R.id.sHost);
	    	sPort = v.findViewById(R.id.sPort);
	    	sslPort = v.findViewById(R.id.sslPort);
    		rHost = v.findViewById(R.id.rHost);
	    	rPort = v.findViewById(R.id.rPort);
	    	user = v.findViewById(R.id.user);
    		pass = v.findViewById(R.id.pass);
	    	sinfo = v.findViewById(R.id.sInfo);
			sPais = v.findViewById(R.id.sPais);
        	usesslpayload = v.findViewById(R.id.useWSpayload);
    		usessl = v.findViewById(R.id.useSSL);
    		usessh = v.findViewById(R.id.useInject);		
    		cPayload = v.findViewById(R.id.cPayload);		
	    	sni = v.findViewById(R.id.sni);
    		slwd = v.findViewById(R.id.mahina);
            drc = v.findViewById(R.id.useDirect);
            pub = v.findViewById(R.id.pubkey);
			//ku = v.findViewById(R.id.ku);
        	ns = v.findViewById(R.id.ns);
			payloadL = (LinearLayout) v.findViewById(R.id.payloadLayout);
			sniL = (LinearLayout) v.findViewById(R.id.sniLayout);
			// 	layotProxy = (LinearLayout) v.findViewById(R.id.layoutProxy);          
			dnsLayout = (LinearLayout) v.findViewById(R.id.slowLayout);
    		dns = v.findViewById(R.id.dns);        
            
			drc.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
					@Override
					public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
						if (isChecked) {
							payloadL.setVisibility(View.VISIBLE);

							sniL.setVisibility(View.GONE);
							dnsLayout.setVisibility(View.GONE);
							//tipo.setText("DIRECT");
							posice = 1;
							//qq2.setVisibility(View.GONE);
							//useudp.setChecked(false); 
							//myEA.putInt("MYRBA",1);
						//	sshhansel.setVisibility(View.VISIBLE);
							//myEA.apply();
							usessh.setChecked(false); 
							usessl.setChecked(false);
							usesslpayload.setChecked(false);
							slwd.setChecked(false);

							// Checkbox 'useDirect' checked
						} else {

							// Checkbox 'useDirect' unchecked
						} 
					}
				});

			// posice = 1;
			// drc.setChecked(true);

			usessh.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
					@Override
					public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
						if (isChecked) {
							payloadL.setVisibility(View.VISIBLE);

							sniL.setVisibility(View.GONE);
							dnsLayout.setVisibility(View.GONE);
							//tipo.setText("SSH/PROXY");
							posice = 2;
							//myEA.putInt("MYRBA",2);
							//myEA.apply();
							//sshhansel.setVisibility(View.VISIBLE);
							//useudp.setChecked(false); 
							drc.setChecked(false);
							usessl.setChecked(false);
							usesslpayload.setChecked(false);
							slwd.setChecked(false);
							// qq2.setVisibility(View.GONE);
							// Checkbox 'useInject' checked
						} else {


							// Checkbox 'useInject' unchecked
						} 
					}
				});

			usessl.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
					@Override
					public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
						if (isChecked) {
							payloadL.setVisibility(View.GONE);

							sniL.setVisibility(View.VISIBLE);
							dnsLayout.setVisibility(View.GONE);
							//tipo.setText("SSH/SSL");
							posice = 3;
							//useudp.setChecked(false); 
							// sshhansel.setVisibility(View.VISIBLE);
							drc.setChecked(false);
							usessh.setChecked(false); 
							usesslpayload.setChecked(false);
							slwd.setChecked(false);
							//qq2.setVisibility(View.GONE);
							// Checkbox 'useSSL' checked
						} else {


							// Checkbox 'useSSL' unchecked
						} 
					}
				});

			usesslpayload.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
					@Override
					public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
						if (isChecked) {

							payloadL.setVisibility(View.VISIBLE);
							//tipo.setText("SSL/PAYLOAD");
							sniL.setVisibility(View.VISIBLE);
							dnsLayout.setVisibility(View.GONE);
							// qq2.setVisibility(View.GONE);
							posice = 4;
							//myEA.putInt("MYRBA",4);
							//myEA.apply();
							drc.setChecked(false);
							// sshhansel.setVisibility(View.VISIBLE);
							//useudp.setChecked(false); 
							usessh.setChecked(false); 
							usessl.setChecked(false);
							slwd.setChecked(false);

							// Checkbox 'useWspayload' checked
						} else {


							// Checkbox 'useWspayload' unchecked
						}
					}
				});


			slwd.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
					@Override
					public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
						if (isChecked) {

							payloadL.setVisibility(View.GONE);

							sniL.setVisibility(View.GONE);
							dnsLayout.setVisibility(View.VISIBLE);
							//tipo.setText("SLOWDNS");
							posice = 5;
							//myEA.putInt("MYRBA",5);
							//myEA.apply();
							//qq2.setVisibility(View.GONE);
							drc.setChecked(false);
							usessh.setChecked(false); 
							//sshhansel.setVisibility(View.VISIBLE);
							//useudp.setChecked(false); 
							usessl.setChecked(false);
							usesslpayload.setChecked(false);

							// Checkbox 'useSlow' checked
						} else {


							// Checkbox 'useSlow' unchecked
						} 
					}
				}); 
            builder.setPositiveButton("Guardar", new DialogInterface.OnClickListener() {
                @Override
                public void onClick(DialogInterface dialog, int p1) {
                    dialog.dismiss();
                    saveedit(position);
                }
            });
            builder.setNegativeButton("Cancelar", new DialogInterface.OnClickListener() {
                @Override
                public void onClick(DialogInterface dialog, int p1) {
                    dialog.dismiss();
                    listener.onCancel();    
                }
            });
            setText(json);
            builder.setView(v);
            dialog = builder.create();
            dialog.show();
		    	
	    }
        catch (JSONException e) {
            listener.onError(e.getMessage());
            //Toasty.error(context, e.getMessage(), 1, true).show();
        }
        
    }

    private void setText(final JSONObject object) {
        new Thread(new Runnable() {
            @Override
            public void run() {
                try {
                     String nameStr = object.getString("Name");
                     String flagStr = object.getString("FLAG");
                     String snameStr = object.getString("ServerIP");
                     String sportStr = object.getString("ServerPort");
                     String sslportStr = object.getString("SSLPort");
                     String sproxyStr = object.getString("ProxyIP");
                     String sproxyportStr = object.getString("ProxyPort");
                     String usernameStr = object.getString("ServerUser");
                     String passwordStr = object.getString("ServerPass");
                     String payloadStr = object.getString("Payload");
                     String sniStr = object.getString("SNI");
                     String slowkeyStr = object.getString("Slowchave");
                     String slowdnsStr = object.getString("Slowdns");
                     String slownameserverStr = object.getString("Nameserver");
                     String infoStr = object.getString("sInfo");
                     String paisstr = object.getString("sPais");
                     
                    new Handler(Looper.getMainLooper()).post(new Runnable() {
                        @Override
                        public void run() {
                            try {
                                sName.setText(nameStr);
                                sFlag.setText(flagStr);
                                sHost.setText(snameStr);
                                sPort.setText(sportStr);
                                sslPort.setText(sslportStr);
                                rHost.setText(sproxyStr);
                                rPort.setText(sproxyportStr);
                                user.setText(usernameStr);
                                pass.setText(passwordStr);
                                cPayload.setText(payloadStr);
                                sni.setText(sniStr);
                                pub.setText(slowkeyStr);
                                dns.setText(slowdnsStr);
                                ns.setText(slownameserverStr);
                                sinfo.setText(infoStr);
                                sPais.setText(paisstr);
                                
                                usessl.setChecked(object.getBoolean("isSSL"));
                                usessh.setChecked(object.getBoolean("isInject"));
                                usesslpayload.setChecked(object.getBoolean("isPayloadSSL"));
                                drc.setChecked(object.getBoolean("isDirect"));
                                //ku.setChecked(json.getBoolean("isSSLRp"));
                                slwd.setChecked(object.getBoolean("isSlow"));
                            } catch (Exception e) {

                            }

                        }
                    });
                } catch (JSONException e) {
                    activity.runOnUiThread(new Runnable() {
                        @Override
                        public void run() {
                            listener.onError(e.getMessage());
                        }
                    });
                    //Toast.makeText(context, e.getMessage(), Toast.LENGTH_SHORT).show();
                }
            }
        }).start();
    }
    
    private void savejson(String content, int posicion, String name, String info, String pais, String flag) {
        try {
            File file = new File(context.getFilesDir(), pth2);
            OutputStream out = new FileOutputStream(file);
            out.write(AESCrypt.encrypt(goku, content).getBytes());
            out.flush();
            out.close();

            activity.runOnUiThread(new Runnable() {
                @Override
                public void run() {
                    listener.onSaved(posicion, name, info, pais, flag);
                }
            });

            
        } catch (Exception e) {
            activity.runOnUiThread(new Runnable() {
                @Override
                public void run() {
                    Toasty.error(context, e.getMessage(), 1, true).show();
                }
            });

        }
    }
    
    private void savedeletedjson(String content, int position) {
        try {
            File file = new File(context.getFilesDir(), pth2);
            OutputStream out = new FileOutputStream(file);
            out.write(AESCrypt.encrypt(goku, content).getBytes());
            out.flush();
            out.close();
            dellistener.onDeleted(position);
        } catch (Exception e) {
            Toasty.error(context, e.getMessage(), 1, true).show();
        }
    }
    
    public void setOnEditedListener(OnEditedListener mlistener) {
        listener = mlistener;
    }
    
    public void setOnDeletedListener(OnDeletedListener mdellistener) {
        dellistener = mdellistener;
    }
    
    public interface OnEditedListener {
        void onSaved(int posicion, String name, String info, String pais, String flag);
        void onError(String error);
        void onCancel();
    }
    
    public interface OnDeletedListener {
        void onDeleted(int position);
        void onError(String error);
        void onCancel();
    }
    
    private void saveedit(int posicion) {
        ExecutorService executor = Executors.newCachedThreadPool();
        executor.execute(new Runnable() {
            @Override
            public void run() {
                try {
                    JSONObject principal = config.getJSONConfig();
                    JSONArray array = principal.getJSONArray("Servers");
                    JSONObject json = array.getJSONObject(posicion);
                    json.put("Name", gettextffomedit(sName));
                    json.put("FLAG", gettextffomedit(sFlag));
                    json.put("ServerIP", gettextffomedit(sHost));
                    json.put("ServerPort", gettextffomedit(sPort));
                    json.put("SSLPort", gettextffomedit(sslPort));
                    json.put("ProxyIP", gettextffomedit(rHost));
                    json.put("ProxyPort", gettextffomedit(rPort));
                    json.put("ServerUser", gettextffomedit(user));
                    json.put("ServerPass", gettextffomedit(pass));
                    json.put("sInfo", gettextffomedit(sinfo));
                    json.put("sPais", gettextffomedit(sPais));
                    
                    json.put("Payload", gettextffomedit(cPayload));
                    json.put("SNI", gettextffomedit(sni));
                    json.put("Slowchave", gettextffomedit(pub));
                    json.put("Nameserver", gettextffomedit(ns));
                    json.put("Slowdns", gettextffomedit(dns));
                    if (usessl.isChecked()){
                        isSSL = true;
                        json.put("isSSL", isSSL);
                    }else{
                        isSSL = false;
                        json.put("isSSL", isSSL);
                    }
                    if (usessh.isChecked()){
                        isSSH = true;
                        json.put("isInject", isSSH);
                    }else{
                        isSSH = false;
                        json.put("isInject", isSSH);
                    }
                    if (usesslpayload.isChecked()){
                        isSSLPayload = true;
                        json.put("isPayloadSSL", isSSLPayload);
                    }else{
                        isSSLPayload = false;
                        json.put("isPayloadSSL", isSSLPayload);
                    }
                    if (drc.isChecked()){
                        drct = true;
                        json.put("isDirect", drct);
                    }else{
                        drct = false;
                        json.put("isDirect", drct);
                    }
                    if (slwd.isChecked()){
                        slw = true;
                        json.put("isSlow", slw);
                    }else{
                        slw = false;
                        json.put("isSlow", slw);
                    }
                    savejson(principal.toString(), posicion, (gettextffomedit(sName)), (gettextffomedit(sinfo))
                            ,(gettextffomedit(sPais)), (gettextffomedit(sFlag)));
                }
                catch (JSONException e) {
                    activity.runOnUiThread(new Runnable() {
                        @Override
                        public void run() {
                            listener.onError(e.getMessage());
                        }
                    });

                } catch (Exception e) {
                    activity.runOnUiThread(new Runnable() {
                        @Override
                        public void run() {
                            listener.onError(e.getMessage());
                        }
                    });
                }
            }
        });
    }

    private String gettextffomedit(TextInputEditText edit) {
        return edit.getText().toString().trim();
    }
    
}
