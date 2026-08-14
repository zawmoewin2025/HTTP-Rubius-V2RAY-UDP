package com.netfreemexico.netfreemx;

import android.content.SharedPreferences;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.netfreemexico.netfreemx.R;
import android.widget.TextView;
import com.netfreemexico.netfreemx.ServerStatusActivity;
import com.netfreemexico.netfreemx.UsersOnline;
import android.os.Bundle;
import android.view.View;
import android.app.Activity;
import android.content.Context;
import com.netfreemexico.netfreemx.status.StatusAdapter;
import com.netfreemexico.netfreemx.status.StatusModel;
import com.netfreemexico.netfreemx.util.ConfigUtil;
import com.netfreemexico.sshservice.config.Settings;
import es.dmoral.toasty.Toasty;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import android.widget.TextView;
import java.util.ArrayList;
import android.text.Html;
import android.widget.ImageView;
import android.graphics.Color;
import android.widget.Toast;
import android.view.animation.Animation;
import android.os.Handler;
import android.view.animation.AnimationUtils;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;

public class ServerStatusActivity extends AppCompatActivity {
    private Toolbar mToolbar;
    private TextView srv1, srv2, srv3, srv4, srv5, srv6, srv7;
    private TextView total;
    private String url1 = "http://199.244.51.209:81/server/online";
    private ImageView actualizar, atras;
    private Settings config;
    private SharedPreferences prefs;
    private SharedPreferences.Editor edit;
    private ConfigUtil configutil;
    private RecyclerView servidores;
    private UsersOnline usuarios;
    private StatusAdapter adapter;
    private List<StatusModel> list;
    private int totalusuarios = 0;
    

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_server_status);
        config = new Settings(this);
        configutil = new ConfigUtil(this);
        usuarios = new UsersOnline(this);
        prefs = config.getPrefsPrivate();
        edit = prefs.edit();
        list = new ArrayList<>();
        servidores = (RecyclerView) findViewById(R.id.servers_recycler);
        servidores.setLayoutManager(new LinearLayoutManager(this));
        adapter = new StatusAdapter(principallist());
        servidores.setAdapter(adapter);
        total = (TextView) findViewById(R.id.resultadosuma);
        actualizar = (ImageView) findViewById(R.id.btnRefrescar);
        atras = (ImageView) findViewById(R.id.atras);
        atras.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onBackPressed();
            }
        });
        
        
        actualizar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Animation animation = AnimationUtils.loadAnimation(ServerStatusActivity.this, R.anim.rotateimage);
                actualizar.startAnimation(animation);
                
                actualizarservers();
            }
        });
    }
    
    private List<StatusModel> principallist() {
        try {
            int numeroservidores = 1;
            Set<String> processedUrls = new HashSet<>();
            for (int i = 0; i < configutil.getServersArray().length(); i++) {
                JSONObject servers = configutil.getServersArray().getJSONObject(i);
                String servername = servers.getString("Name");
                String serverurl = servers.getString("UsersOnlineURL");
                if (!processedUrls.contains(serverurl)) {
                    StatusModel model = new StatusModel();
                    model.setServename("Servidor " + String.valueOf(numeroservidores));
                    model.setServerURL(serverurl);
                    list.add(model);
                    numeroservidores ++;
                    processedUrls.add(serverurl);
                }
                
            }
            
        } catch (JSONException e) {
            Toasty.error(ServerStatusActivity.this, e.getMessage(), 1, true).show();
        }
        
        return list;
    }
    
    private void actualizarservers() {
        try {
            for (int i = 0; i < list.size(); i++) {
                String urlserver = list.get(i).getServerURL();
                int conectados = usuarios.UsuariosOnline(url1);
                StatusModel modelo = list.get(i);
                modelo.setConectados(conectados);
                totalusuarios += conectados;
            }
            adapter.notifyDataSetChanged();
            updatetotal(totalusuarios);
        } catch (Exception e) {
            Toasty.error(ServerStatusActivity.this, e.getMessage(), 1, true).show();
        }
    }
    
    private void updatetotal(int resultado) {
        String resultadosuma = String.valueOf(resultado);
        if (resultado < 100){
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
        
        totalusuarios = 0;
    }

    


}
