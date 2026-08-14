package com.netfreemexico.netfreemx;

import android.app.Activity;
import android.content.Context;
import es.dmoral.toasty.Toasty;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import android.widget.TextView;
import java.util.ArrayList;
import android.text.Html;
import android.graphics.Color;
import android.widget.Toast;

public class UsersOnline {
    
    String URLServer;
    TextView SRV;
    Activity activity;
    int users;
    
    public UsersOnline (String ServerURL, TextView srv, Activity mActivity) {
        this.URLServer = ServerURL;
        this.SRV = srv;
        this.activity = mActivity;
    }
    
    public UsersOnline(Activity mActivity) {
        this.activity = mActivity;
    }
    
    public int UsuariosOnline (String urlserver) {
        new Thread(new Runnable(){
			public void run(){
			    final ArrayList<String> urls=new ArrayList<String>();
				try {
					//AQUI VAI A URL DO SEU SERVER COM OS ONLINE

					URL url = new URL(urlserver);
					
					//URL url = new URL("http://seuip:8888/server/online");
					
					HttpURLConnection conn=(HttpURLConnection) url.openConnection();
					conn.setConnectTimeout(3000);

					BufferedReader in = new BufferedReader(new InputStreamReader(conn.getInputStream()));

					String str;
					while ((str = in.readLine()) != null) {
						urls.add(str);
					}
					in.close();
                    users = Integer.parseInt((urls.get(0)));    
				} catch (Exception e) {
                    activity.runOnUiThread(new Runnable() {
                        @Override
                        public void run() {
                            Toasty.error(activity, e.getMessage(), 1, true).show();
                        }
                    });
                    
					//Log.d("MyTag",e.toString());
                    users = 0;  
				}
                
                
                    
                //users = Integer.parseInt((urls.get(0)));
                        
                
			}
		}).start();
        
        return users;
        
    }
    
    public void Verificar () {
        new Thread(new Runnable(){
			public void run(){
				final ArrayList<String> urls=new ArrayList<String>();
                try {
                    Thread.sleep(3*1100);

                } catch (Exception e) {
                    activity.runOnUiThread(new Runnable() {
                        @Override
                        public void run() {
                            Toasty.error(activity, e.getMessage(), 1, true).show();
                        }
                    });
                }    
				try {
					//AQUI VAI A URL DO SEU SERVER COM OS ONLINE

					URL url = new URL(URLServer);
					
					//URL url = new URL("http://seuip:8888/server/online");
					
					HttpURLConnection conn=(HttpURLConnection) url.openConnection();
					conn.setConnectTimeout(3000);

					BufferedReader in = new BufferedReader(new InputStreamReader(conn.getInputStream()));

					String str;
					while ((str = in.readLine()) != null) {
						urls.add(str);
					}
					in.close();
				} catch (Exception e) {
					//Log.d("MyTag",e.toString());
				}

				activity.runOnUiThread(new Runnable(){
					public void run(){

						try{
							//TENTA OBTER INFOS
							final String nomedoserver = "";
							final String onlineservergreen = getColoredSpanned((urls.get(0)) ,"#228b22");
							final String onlineserverorange = getColoredSpanned((urls.get(0)),"#ffbc40");
							final String onlineserverred = getColoredSpanned((urls.get(0)) ,"#FF0000");
							//SETA INFOS
							int onlines = Integer.parseInt((urls.get(0)));

							if (onlines <=29){
								SRV.setText(Html.fromHtml(onlineservergreen));

							}
							if (onlines >=30){
								SRV.setText(Html.fromHtml(onlineserverorange));

							}
							if (onlines >=70){
								SRV.setText(Html.fromHtml(onlineserverred));
							}


						} catch (Exception e) {
							e.printStackTrace();
							//SETA TEXTVIEW COM ERRO
							final String nomedoserver = "";
							final String erroinfo = getColoredSpanned("","#0256a4");
							
							SRV.setText(Html.fromHtml("Fallo al actualizar"));


						}


					}
				});
			}
		}).start();
    }
    
    private String getColoredSpanned(String text, String color) {
		String input = "<font color=" + color + ">" + text + "</font>";
		return input;
	}
    
    public void SumarUsuarios(TextView srv1, TextView srv2, TextView srv3, TextView srv4, TextView srv5, TextView srv6, TextView srv7, TextView total, Context context) {
        new Thread(new Runnable(){
            public void run(){
                final ArrayList<String> urls=new ArrayList<String>();
                try {
                    Thread.sleep(3*1100);

                } catch (Exception e) {
                    //Log.d("MyTag",e.toString());
                }

                activity.runOnUiThread(new Runnable(){
                    public void run(){

                        try{
                            //TENTA OBTER INFOS
                            String n1,n2,n3,n4,n5,n6,n7;
                            n1 = srv1.getText().toString(); int A = Integer.parseInt(n1);
                            n2 = srv2.getText().toString(); int B = Integer.parseInt(n2);
                            n3 = srv3.getText().toString(); int C = Integer.parseInt(n3);
                            n4 = srv4.getText().toString(); int D = Integer.parseInt(n4);
                            n5 = srv5.getText().toString(); int E = Integer.parseInt(n5);
                            n6 = srv6.getText().toString(); int F = Integer.parseInt(n6);
                            n7 = srv7.getText().toString(); int G = Integer.parseInt(n7);

                            int resultado=A+B+C+D+E+F+G;
                            String resultadosuma=String.valueOf(resultado);




                            if (resultado >=50){
                                total.setTextColor(Color.parseColor("#4be62c"));
                                total.setText(resultadosuma);
                            }
                            if (resultado >=100){
                                total.setTextColor(Color.parseColor("#a7e62c"));
                                total.setText(resultadosuma);
                            }
                            if (resultado >=150){
                                total.setTextColor(Color.parseColor("#c5e62c"));
                                total.setText(resultadosuma);
                            }
                            if (resultado >=200){
                                total.setTextColor(Color.parseColor("#e6d22c"));
                                total.setText(resultadosuma);
                            }
                            if (resultado >=300){
                                total.setTextColor(Color.parseColor("#e6b82c"));
                                total.setText(resultadosuma);
                            }
                            if (resultado >=400){
                                total.setTextColor(Color.parseColor("#e69e2c"));
                                total.setText(resultadosuma);
                            }
                            if (resultado >=500){
                                total.setTextColor(Color.parseColor("#e6582c"));
                                total.setText(resultadosuma);
                            }
                            if (resultado >=700){
                                total.setTextColor(Color.parseColor("#e63e2c"));
                                total.setText(resultadosuma);
                            }


                        } catch (Exception e) {
                            e.printStackTrace();
                            Toast.makeText(context, e.getMessage(), Toast.LENGTH_SHORT).show();

                        }


                    }
                });
            }
        }).start();
    }
}
