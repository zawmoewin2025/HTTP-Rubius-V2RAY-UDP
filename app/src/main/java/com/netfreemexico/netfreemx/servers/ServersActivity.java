package com.netfreemexico.netfreemx.servers;


import static com.netfreemexico.netfreemx.util.Utils.goku;
import static com.netfreemexico.sshservice.NetFreeMXCore.pth2;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.telephony.TelephonyManager;

import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.ViewTreeObserver;
import android.view.inputmethod.InputMethodManager;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.SearchView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.MenuItemCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import com.google.android.material.appbar.AppBarLayout;
import com.netfreemexico.netfreemx.NetFreeMXMainActivity;
import com.netfreemexico.netfreemx.R;
import com.netfreemexico.netfreemx.listener.OnDataSaved;

import com.netfreemexico.netfreemx.status.ListAdapter;
import com.netfreemexico.netfreemx.util.AESCrypt;
import com.netfreemexico.netfreemx.util.CargarDatos;
import com.netfreemexico.netfreemx.util.ConfigUtil;

import com.netfreemexico.netfreemx.util.Utils;
import com.netfreemexico.sshservice.config.Settings;
import com.netfreemexico.sshservice.logger.SkStatus;
import es.dmoral.toasty.Toasty;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.Reader;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

import com.google.android.material.textfield.TextInputEditText;
import java.util.TreeSet;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.stream.Collectors;
import org.json.JSONArray;
import org.json.JSONException;
import android.view.View;
import org.json.JSONObject;

public class ServersActivity extends AppCompatActivity implements SearchView.OnQueryTextListener {
    
    private RecyclerView serversrecycler;
    private List<ServersModel> servidores;
    private List<ServersModel> defaultlist;
    private ServersAdapter adaptador;
    private ConfigUtil config;
    private Settings mConfig;
    private ImageButton clear;
    private SearchView searchedit;
    private ScrollView scrolldialog;
    private InputMethodManager inputmetodo;
    private boolean escribiendo = false;
    private boolean isSearchViewVisible = true;
    private boolean issearchexpanded = false;
    private AlertDialog.Builder builder;
    private LinearLayout searchlayout;
    private ActionBar actionbar;
    private Toolbar toolbar;
    private AlertDialog dialog;
    private AppBarLayout barlayout;
    private boolean isSSL;
	private boolean isSSH;
	private boolean isSSLPayload, slw, drct, drcth;
    TextInputEditText sName,sFlag,sHost,sPort,sslPort,rHost,rPort,user,pass,sinfo,usersurl,checkuser,pub,ns,dns,cPayload,sni,sPais;
    CheckBox drc,usessh,usessl,usesslpayload,slwd;
    private MenuItem search;
    private MenuItem agregar;
    private MenuItem cancelar;
    private MenuItem editar;
    private MenuItem eliminar, ordenardefault, ordenaraz, ordencompania;
    private int positionlong;
    private ServersDialog dialogs;
    private boolean iseditando = false;
    private boolean isbarhide = false;
	private LinearLayout payloadL;

	private LinearLayout sniL;
	private int posice;
	private LinearLayout dnsLayout;
    private ExecutorService executor;
    private Handler handler;
    private LottieAnimationView loading;
    private static final int ORDENADOAZ = 1;
    private static final int ORDENADODEFAULT = 0;
    private static final int ORDENARCOMPANIA = 2;
    private int tipoordenado;
    private String compania;
    SharedPreferences prefs;
	SharedPreferences.Editor edit;
    
    
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_servers);
        mConfig = new Settings(this);
        executor = Executors.newSingleThreadExecutor();
        handler = new Handler(Looper.getMainLooper());
        loading = findViewById(R.id.servers_animation);
        loading.loop(true);
        loading.playAnimation();
        toolbar = findViewById(R.id.toolbar);
        dialogs = new ServersDialog(this, this);
        toolbar.setTitle("Servidores");
        toolbar.setTitleTextColor(Color.WHITE);
        TelephonyManager manager = (TelephonyManager) getSystemService(Context.TELEPHONY_SERVICE);
        compania = manager.getSimOperatorName();
        prefs = mConfig.getPrefsPrivate();
        edit = prefs.edit();
        tipoordenado = prefs.getInt(Settings.ORDENADO, 0);
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        actionbar = getSupportActionBar();
        barlayout = findViewById(R.id.bar_main);
        inputmetodo = (InputMethodManager)getSystemService(Context.INPUT_METHOD_SERVICE);
        config = new ConfigUtil(this);
        serversrecycler = findViewById(R.id.recycler_servers);
        servidores = new ArrayList<>();
        defaultlist = new ArrayList<>();
        if (tipoordenado == ORDENADODEFAULT) {
            setlista(new onListLoaded() {
                @Override
                public void onLoaded() {
                    adaptador.setCompleteList(servidores);
                    loading.cancelAnimation();
                    loading.setVisibility(View.GONE);
                }
            });
        } else if (tipoordenado == ORDENADOAZ) {
            setlistaaz(new onListLoaded() {
                @Override
                public void onLoaded() {
                    adaptador.setCompleteList(servidores);
                    loading.cancelAnimation();
                    loading.setVisibility(View.GONE);    
                }
            });
        } else if (tipoordenado == ORDENARCOMPANIA) {
            if (compania != null || !compania.isEmpty()) {
                setlistacompania(new onListLoaded() {
                    @Override
                    public void onLoaded() {
                        adaptador.setCompleteList(servidores);
                        loading.cancelAnimation();
                        loading.setVisibility(View.GONE);    
                    }
                });
            } else {
                Toasty.warning(ServersActivity.this, "No se pudo obtener el nombre de la compañia, mostrando lista por defecto");
                setlista(new onListLoaded() {
                    @Override
                    public void onLoaded() {
                        adaptador.setCompleteList(servidores);
                        loading.cancelAnimation();
                        loading.setVisibility(View.GONE);    
                    }
                });
            }
        }
        serversrecycler.setLayoutManager(new LinearLayoutManager(this));
        serversrecycler.addOnScrollListener(new RecyclerView.OnScrollListener() {
            int totalItemCount, lastVisibleItem;
            boolean isLoading = false;    
            @Override
            public void onScrollStateChanged(@NonNull RecyclerView recyclerView, int newState) {
                super.onScrollStateChanged(recyclerView, newState);
                    
                if (inputmetodo.isActive() && escribiendo || issearchexpanded) {
                    inputmetodo.hideSoftInputFromWindow(serversrecycler.getWindowToken(), 0);
                }
            }
        });
        adaptador = new ServersAdapter(servidores, this);
        adaptador.setOnItemClickListener(new ServersAdapter.OnItemClickListener() {

				@Override
				public void onItemLongClick(int position) {
					
					ServersModel modelservers = servidores.get(position);
					boolean iscustom = modelservers.IsCustomServer();
					if (iscustom) {
						iseditando = true;    
						ServersActivity.this.positionlong = position;
						try {
							viewtoolsmenu(modelservers.getServername());
						} catch (Exception e) {

						}

						barlayout.setExpanded(true);
					}
					
					
				}
				
				@Override
				public void onItemClick(int posicion) {
					loadServerData(posicion);
				}
			});
				
	
            
        serversrecycler.setAdapter(adaptador);
        dialogs.setOnDeletedListener(new ServersDialog.OnDeletedListener() {
            @Override
            public void onDeleted(int posicion) {
                servidores.remove(posicion);    
                adaptador.notifyItemRemoved(posicion);    
                hidetoolsmenu();    
                ServersActivity.this.iseditando = false;
            }
            @Override
            public void onError(String error) {
                ServersActivity.this.iseditando = false;   
                hidetoolsmenu();    
                Toasty.error(ServersActivity.this, error, 1, true).show();
            }
            @Override
            public void onCancel() {
                iseditando = false;
                hidetoolsmenu();    
            }
        });
        
        dialogs.setOnEditedListener(new ServersDialog.OnEditedListener() {
            @Override
            public void onSaved(int posicion, String name, String info, String pais, String flag) {
                ServersModel model = servidores.get(posicion);
                model.setServername(name);
                model.setServerinfo(info);
                model.setServerPais(pais);
                model.setServerFlag(flag);
                adaptador.notifyItemChanged(posicion);    
                hidetoolsmenu();
                ServersActivity.this.iseditando = false;     
            }
            @Override
            public void onError(String error) {
                ServersActivity.this.iseditando = false;   
                hidetoolsmenu();    
                Toasty.error(ServersActivity.this, error, 1, true).show();
            }    
            @Override
            public void onCancel() {
                ServersActivity.this.iseditando = false;
                hidetoolsmenu();    
            }    
        });
        
        barlayout.addOnOffsetChangedListener(new AppBarLayout.OnOffsetChangedListener() {
            @Override
            public void onOffsetChanged(AppBarLayout appBarLayout, int verticalOffset) {
                if (Math.abs(verticalOffset) == appBarLayout.getTotalScrollRange()) {
                    isbarhide = true;
                } else {
                    isbarhide = false;
                }
            }    
        });
    }
    
    private void mostraraz() {
        loading.playAnimation();
        loading.setVisibility(View.VISIBLE);
        Comparator<ServersModel> comparator = new Comparator<ServersModel>() {
            @Override
            public int compare(ServersModel item1, ServersModel item2) {
                return item1.getServername().compareToIgnoreCase(item2.getServername());
            }
        };

        List<ServersModel> ordenada = null;
        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.N) {
            ordenada = servidores.stream().sorted(comparator).collect(Collectors.toList());
        }
        adaptador.setlistaaz(ordenada, new ServersAdapter.onListChanged() {
            @Override
            public void onChanged() {
                loading.setVisibility(View.GONE);    
                loading.cancelAnimation();
            }
        });
        serversrecycler.scrollToPosition(0);
    }
	
	private void saveSpinner(int position){
		SharedPreferences prefs = mConfig.getPrefsPrivate();
		SharedPreferences.Editor edit = prefs.edit();
		edit.putInt("LastSelectedServer", position);
		edit.apply();
	}
	private void loadServerData(int pos1) {
		try {
			SharedPreferences prefs = mConfig.getPrefsPrivate();
			SharedPreferences.Editor edit = prefs.edit();

			String ssh_server = config.getServersArray().getJSONObject(pos1).getString("ServerIP");
			String remote_proxy = config.getServersArray().getJSONObject(pos1).getString("ProxyIP");
			String proxy_port = config.getServersArray().getJSONObject(pos1).getString("ProxyPort");
            String ssh_user = config.getServersArray().getJSONObject(pos1).getString("ServerUser");
            String ssh_pass = config.getServersArray().getJSONObject(pos1).getString("ServerPass");
			String ssh_port = config.getServersArray().getJSONObject(pos1).getString("ServerPort");
			String ssl_port = config.getServersArray().getJSONObject(pos1).getString("SSLPort");
	 //		String hansel = android.provider.Settings.Secure.getString(getContentResolver(),android.provider.Settings.Secure.ANDROID_ID);
			String payload = config.getServersArray().getJSONObject(pos1).getString("Payload");
			String sni = config.getServersArray().getJSONObject(pos1).getString("SNI");
			String chaveKey = config.getServersArray().getJSONObject(pos1).getString("Slowchave");
			String serverNameKey = config.getServersArray().getJSONObject(pos1).getString("Nameserver");
			String dnsKey = config.getServersArray().getJSONObject(pos1).getString("Slowdns");

		
				edit.putString(Settings.USUARIO_KEY, ssh_user);
				edit.putString(Settings.SENHA_KEY, ssh_pass);
			edit.putString(Settings.SERVIDOR_KEY, ssh_server);
			edit.putString(Settings.PROXY_IP_KEY, remote_proxy);
			edit.putString(Settings.PROXY_PORTA_KEY, proxy_port);
			
			boolean sslType = config.getServersArray().getJSONObject(pos1).getBoolean("isSSL");

			boolean sslpayload = config.getServersArray().getJSONObject(pos1).getBoolean("isPayloadSSL");

			boolean inject = config.getServersArray().getJSONObject(pos1).getBoolean("isInject");

			boolean direct = config.getServersArray().getJSONObject(pos1).getBoolean("isDirect");

			boolean slow = config.getServersArray().getJSONObject(pos1).getBoolean("isSlow");

            //SSH DIRECT
			if (direct)
			{
				prefs.edit().putBoolean(Settings.PROXY_USAR_DEFAULT_PAYLOAD, false).apply();
				prefs.edit().putInt(Settings.TUNNELTYPE_KEY, Settings.bTUNNEL_TYPE_SSH_DIRECT).apply();

				prefs.edit().putString(Settings.SERVIDOR_KEY, ssh_server).apply();
				prefs.edit().putString(Settings.SERVIDOR_PORTA_KEY, ssh_port).apply();

				prefs.edit().putString(Settings.PROXY_IP_KEY, remote_proxy).apply();
				prefs.edit().putString(Settings.PROXY_PORTA_KEY, proxy_port).apply();
				prefs.edit().putString(Settings.CUSTOM_PAYLOAD_KEY, payload).apply();
			}

			//SSH PROXY
			if (inject)
			{
				prefs.edit().putBoolean(Settings.PROXY_USAR_DEFAULT_PAYLOAD, false).apply();
				prefs.edit().putInt(Settings.TUNNELTYPE_KEY, Settings.bTUNNEL_TYPE_SSH_PROXY).apply();

				prefs.edit().putString(Settings.SERVIDOR_KEY, ssh_server).apply();
				prefs.edit().putString(Settings.SERVIDOR_PORTA_KEY, ssh_port).apply();

				prefs.edit().putString(Settings.PROXY_IP_KEY, remote_proxy).apply();
				prefs.edit().putString(Settings.PROXY_PORTA_KEY, proxy_port).apply();
				prefs.edit().putString(Settings.CUSTOM_PAYLOAD_KEY, payload).apply();
			}


            //SSH SSL
			if (sslType)
			{
				prefs.edit().putBoolean(Settings.PROXY_USAR_DEFAULT_PAYLOAD, true).apply();
				prefs.edit().putInt(Settings.TUNNELTYPE_KEY, Settings.bTUNNEL_TYPE_SSH_SSL).apply();

				prefs.edit().putString(Settings.SERVIDOR_KEY, ssh_server).apply();
				prefs.edit().putString(Settings.SERVIDOR_PORTA_KEY, ssl_port).apply();

				prefs.edit().putString(Settings.PROXY_IP_KEY, remote_proxy).apply();
				prefs.edit().putString(Settings.PROXY_PORTA_KEY, proxy_port).apply();

				prefs.edit().putString(Settings.CUSTOM_PAYLOAD_KEY, payload).apply();
				prefs.edit().putString(Settings.CUSTOM_SNI, sni).apply();

			}
			//SSL PAYLOAD
			if (sslpayload)
			{
				prefs.edit().putBoolean(Settings.PROXY_USAR_DEFAULT_PAYLOAD, false).apply();
				prefs.edit().putInt(Settings.TUNNELTYPE_KEY, Settings.bTUNNEL_TYPE_PAY_SSL).apply();

				prefs.edit().putString(Settings.SERVIDOR_KEY, ssh_server).apply();
				prefs.edit().putString(Settings.SERVIDOR_PORTA_KEY, ssl_port).apply();

				prefs.edit().putString(Settings.CUSTOM_PAYLOAD_KEY, payload).apply();
				prefs.edit().putString(Settings.CUSTOM_SNI, sni).apply();

			}

	
	//SLOW DIRECT
	if (slow)
	{

        prefs.edit().putString(Settings.CHAVE_KEY, chaveKey).apply();

        prefs.edit().putString(Settings.NAMESERVER_KEY, serverNameKey).apply();
        prefs.edit().putString(Settings.DNS_KEY, dnsKey).apply();

        prefs.edit().putString(Settings.SERVIDOR_KEY, ssh_server).apply();
        prefs.edit().putString(Settings.SERVIDOR_PORTA_KEY, ssh_port).apply();

        prefs.edit().putBoolean(Settings.PROXY_USAR_DEFAULT_PAYLOAD, true).apply();
        prefs.edit().putInt(Settings.TUNNELTYPE_KEY, Settings.bTUNNEL_TYPE_SLOWDNS).apply();
	}

	edit.apply();
     saveSpinner(pos1);
            NetFreeMXMainActivity.updateMainViews(getApplicationContext());
      finish();      

    } catch (Exception e) {
		SkStatus.logInfo(e.getMessage());
    }
	}

    private void setlista(onListLoaded listener) {
        ExecutorService executor = Executors.newCachedThreadPool();
        executor.execute(new Runnable() {
            @Override
            public void run() {
                try {
                    for (int i = 0; i < config.getServersArray().length(); i++) {
                        JSONObject servers = config.getServersArray().getJSONObject(i);
                        ServersModel modelo = new ServersModel();
                        String nombre = servers.getString("Name");
                        
                        String pais = servers.getString("sPais");
                        String flag = servers.getString("FLAG");
                        

                        
                        modelo.setServername(nombre);
                        modelo.setServerPais(pais);
                        modelo.setServerFlag(flag);
                        modelo.setServerPosition(i);
                        servidores.add(modelo);

                        runOnUiThread(new Runnable() {
                            @Override
                            public void run() {
                                adaptador.notifyDataSetChanged();
                            }
                        });
                    }

                    runOnUiThread(new Runnable() {
                        @Override
                        public void run() {
                            listener.onLoaded();
                        }
                    });

                } catch (JSONException e) {


                }

            }
        });
    }


    private void setlistaaz(onListLoaded listener) {
        ExecutorService executor = Executors.newCachedThreadPool();
        executor.execute(new Runnable() {
            @Override
            public void run() {
                try {
                    for (int i = 0; i < config.getServersArray().length(); i++) {
                        JSONObject servers = config.getServersArray().getJSONObject(i);
                        ServersModel modelo = new ServersModel();
                        String nombre = servers.getString("Name");
                        
                        String pais = servers.getString("sPais");
                        String flag = servers.getString("FLAG");
                        

                        
                        modelo.setServername(nombre);
                        modelo.setServerPais(pais);
                        modelo.setServerFlag(flag);
                        modelo.setServerPosition(i);
                        servidores.add(modelo);
                        Collections.sort(servidores, new Comparator<ServersModel>() {
                            @Override
                            public int compare(ServersModel item1, ServersModel item2) {
                                return item1.getServername().compareToIgnoreCase(item2.getServername());
                            }
                        });
                        ServersActivity.this.runOnUiThread(new Runnable() {
                            @Override
                            public void run() {
                                adaptador.notifyDataSetChanged();
                            }
                        });

                    }
                    ServersActivity.this.runOnUiThread(new Runnable() {
                        @Override
                        public void run() {
                            listener.onLoaded();
                        }
                    });
                } catch (JSONException e) {
                    Toasty.error(ServersActivity.this, e.getMessage(), 1, true).show();
                }
            }
        });
    }
    
    private void setlistacompania(onListLoaded listener) {
        ExecutorService executor = Executors.newCachedThreadPool();
        executor.execute(new Runnable() {
            @Override
            public void run() {
                try {
                    for (int i = 0; i < config.getServersArray().length(); i++) {
                        JSONObject servers = config.getServersArray().getJSONObject(i);
                        ServersModel modelo = new ServersModel();
                        String nombre = servers.getString("Name");
                        
                        String pais = servers.getString("sPais");
                        String flag = servers.getString("FLAG");
                        
                            

                        if (nombre.toLowerCase().contains(compania.toLowerCase())) {
                            
                            modelo.setServername(nombre);
                            modelo.setServerPais(pais);
                            modelo.setServerPosition(i);
                            modelo.setServerFlag(flag);
                            servidores.add(modelo);
                            ServersActivity.this.runOnUiThread(new Runnable() {
                                @Override
                                public void run() {
                                    adaptador.notifyDataSetChanged();
                                }
                            });
                        } else {
                            continue;
                        }

                    }
                    ServersActivity.this.runOnUiThread(new Runnable() {
                        @Override
                        public void run() {
                            listener.onLoaded();
                        }
                    });
                } catch (JSONException e) {
                    Toasty.error(ServersActivity.this, e.getMessage(), 1, true).show();
                }
            }
        });
    }
    
    
    /**private void setlista() {
        try {
            for (int i = 0; i < config.getServersArray().length(); i++) {
                JSONObject servers = config.getServersArray().getJSONObject(i);
                ServersModel modelo = new ServersModel();
                String nombre = servers.getString("Name");
                String info = servers.getString("sInfo");
                String pais = servers.getString("sPais");
                boolean iscustom = servers.getBoolean("isCustomServer");
                
                if (info.isEmpty() || info == null) {
                    modelo.setServerinfo(getString(R.string.app_name));
                } else {
                    modelo.setServerinfo(info);
                }
                modelo.setServername(nombre);
                modelo.setIsCustomServer(iscustom);
                modelo.setServerPais(pais);
                modelo.setServerPosition(i);
                servidores.add(modelo);
            }
        } catch (JSONException e) {
            Toasty.error(this, e.getMessage(), 1, true).show();
        }
    }**/
    
    @Override
    public boolean onQueryTextSubmit(String s) {
        escribiendo = false;
        return false;
    }

    @Override
    public boolean onQueryTextChange(String s) {
        escribiendo = true;
        adaptador.filtrar(s, ServersActivity.this);
        return false;
    }
    
    private void viewtoolsmenu(String name) {
        toolbar.setTitle("Seleccionado:");
        toolbar.setSubtitle(name);
        toolbar.setSubtitleTextColor(Color.parseColor("#FF9E00FF"));
        search.setVisible(false);
        agregar.setVisible(false);
        cancelar.setVisible(true);
        editar.setVisible(true);
        eliminar.setVisible(true);
        
    }
    
    private void hidetoolsmenu() {
        toolbar.setTitle("Servidores");
        toolbar.setSubtitle("");
        cancelar.setVisible(false);
        editar.setVisible(false);
        eliminar.setVisible(false);
        search.setVisible(true);
        agregar.setVisible(true);
        
    }
    
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        MenuInflater inflater = getMenuInflater();
        inflater.inflate(R.menu.servers_menu, menu);
        search = menu.findItem(R.id.menu_search);
        searchedit = (SearchView) search.getActionView();
        agregar = menu.findItem(R.id.menu_customserver);
        editar = menu.findItem(R.id.menu_editserver);
        cancelar = menu.findItem(R.id.menu_cancelar);
        eliminar = menu.findItem(R.id.menu_delete);
        ordenardefault = menu.findItem(R.id.ordenardefault);
        ordenaraz = menu.findItem(R.id.ordenaraz);
        ordencompania = menu.findItem(R.id.ordenarsim);
        if (tipoordenado == ORDENADODEFAULT) {
            ordenardefault.setChecked(true);
        } else if (tipoordenado == ORDENADOAZ) {
            ordenaraz.setChecked(true);
        } else if (tipoordenado == ORDENARCOMPANIA) {
            ordencompania.setChecked(true);
        }
        searchedit.setQueryHint("Buscar");
        searchedit.setOnQueryTextListener(this);
        search.setOnActionExpandListener(new MenuItem.OnActionExpandListener() {
            @Override
            public boolean onMenuItemActionExpand(MenuItem item) {
                // El SearchView se expandió, no hacer nada aquí
                issearchexpanded = true;    
                return true;
            }

            @Override
            public boolean onMenuItemActionCollapse(MenuItem item) {
                issearchexpanded = false;    
                if (inputmetodo.isActive()) {
                    inputmetodo.hideSoftInputFromWindow(serversrecycler.getWindowToken(), 0);
                }
                
                if (servidores.size() == 0) {
                    searchedit.setQuery("", false);
                    adaptador.verlistacompleta(new ServersAdapter.onListChanged() {
                        @Override
                        public void onChanged() {
                            
                        }
                    });
                }
                return true;
            }
        });
        return true;
    }
    
    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        
        switch (item.getItemId()) {
            case R.id.menu_customserver:
                loadcustomserver();
                break;
            
            case R.id.menu_cancelar:
                iseditando = false;
                hidetoolsmenu();
                break;
            
            case R.id.menu_delete:
                dialogs.eliminar(positionlong);
                break;
            
            case R.id.menu_editserver:
                dialogs.loadedit(positionlong);
                break;
            
            case R.id.ordenaraz:
                if (item.isChecked()) {
                    item.setChecked(false);
                } else {
                    loading.playAnimation();
                    loading.setVisibility(View.VISIBLE);
                    item.setChecked(true);
                    edit.putInt(Settings.ORDENADO, ORDENADOAZ);
                    edit.apply();
                    adaptador.clearalllist();
                    setlistaaz(new onListLoaded() {
                        @Override
                        public void onLoaded() {
                            adaptador.setCompleteList(servidores);
                            loading.setVisibility(View.GONE);
                            loading.cancelAnimation();      
                        }
                    });
                }
                break;
            
            case R.id.ordenardefault:
                if (item.isChecked()) {
                    item.setChecked(false);
                } else {
                    loading.playAnimation();
                    loading.setVisibility(View.VISIBLE);
                    item.setChecked(true);
                    edit.putInt(Settings.ORDENADO, ORDENADODEFAULT);
                    edit.apply();
                    adaptador.clearalllist();
                    setlista(new onListLoaded() {
                        @Override
                        public void onLoaded() {
                            adaptador.setCompleteList(servidores);
                            loading.setVisibility(View.GONE);
                            loading.cancelAnimation();      
                        }
                    });
                }
                break;
               
            case R.id.ordenarsim:
                if (item.isChecked()) {
                    item.setChecked(false);
                } else {
                    loading.playAnimation();
                    loading.setVisibility(View.VISIBLE);
                    item.setChecked(true);
                    edit.putInt(Settings.ORDENADO, ORDENARCOMPANIA);
                    edit.apply();
                    adaptador.clearalllist();
                    setlistacompania(new onListLoaded() {
                        @Override
                        public void onLoaded() {
                            adaptador.setCompleteList(servidores);
                            loading.setVisibility(View.GONE);
                            loading.cancelAnimation();      
                        }
                    });
                }
                break;
            
        }
        
        return super.onOptionsItemSelected(item);
    }
    
    private void loadcustomserver() {
        builder = new AlertDialog.Builder(this, R.style.AlertDialogTheme);
        View v = LayoutInflater.from(ServersActivity.this).inflate(R.layout.custom_server, null);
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
        builder.setView(v);
        builder.setPositiveButton("Guardar", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int p1) {
                dialog.dismiss();    
                savenewserver();
            }
        });
        builder.setNegativeButton("Cancelar", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int p1) {
                dialog.dismiss();
            }
        });
        dialog = builder.create();
        dialog.show();
    }
    
    private String textfromedit(TextInputEditText texto) {
        return texto.getText().toString().trim();
    }
    
    private void savenewserver() {
        ExecutorService executor = Executors.newCachedThreadPool();
        executor.execute(new Runnable() {
            @Override
            public void run() {
                try {
                    JSONObject principal = config.getJSONConfig();
                    final JSONArray array = principal.getJSONArray("Servers");
                    JSONObject object = new JSONObject();

                    object.put("Name", gettextfromedit(sName));
                    object.put("FLAG", gettextfromedit(sFlag));
                    object.put("ServerIP", gettextfromedit(sHost));
                    object.put("ServerPort", gettextfromedit(sPort));
                    object.put("SSLPort", gettextfromedit(sslPort));
                    object.put("ProxyIP", gettextfromedit(rHost));
                    object.put("ProxyPort", gettextfromedit(rPort));
                    object.put("ServerUser", gettextfromedit(user));
                    object.put("ServerPass", gettextfromedit(pass));
                    object.put("sPais", gettextfromedit(sPais));
                    object.put("sInfo", gettextfromedit(sinfo));
                    
                    object.put("Payload", gettextfromedit(cPayload));
                    object.put("SNI", gettextfromedit(sni));
                    object.put("Slowchave", gettextfromedit(pub));
                    object.put("Nameserver", gettextfromedit(ns));
                    object.put("isCustomServer", true);
                    object.put("Slowdns", gettextfromedit(dns));
                    if (usessl.isChecked()){
                        isSSL = true;
                        object.put("isSSL", isSSL);
                    }else{
                        isSSL = false;
                        object.put("isSSL", isSSL);
                    }
                    if (usessh.isChecked()){
                        isSSH = true;
                        object.put("isInject", isSSH);
                    }else{
                        isSSH = false;
                        object.put("isInject", isSSH);
                    }
                    if (usesslpayload.isChecked()){
                        isSSLPayload = true;
                        object.put("isPayloadSSL", isSSLPayload);
                    }else{
                        isSSLPayload = false;
                        object.put("isPayloadSSL", isSSLPayload);
                    }
                    if (drc.isChecked()){
                        drct = true;
                        object.put("isDirect", drct);
                    }else{
                        drct = false;
                        object.put("isDirect", drct);
                    }
                    if (slwd.isChecked()){
                        slw = true;
                        object.put("isSlow", slw);
                    }else{
                        slw = false;
                        object.put("isSlow", slw);
                    }
                    array.put(object);
                    try {
                        File file = new File(getFilesDir(), pth2);
                        OutputStream out = new FileOutputStream(file);
                        out.write(AESCrypt.encrypt(goku, principal.toString()).getBytes());
                        out.flush();
                        out.close();
                    } catch (Exception e) {
                        runOnUiThread(new Runnable() {
                            @Override
                            public void run() {
                                Toasty.error(getApplicationContext(), e.getMessage(), 1, true).show();
                            }
                        });
                    }

                    int nuevaposicion = array.length() - 1;
                    ServersModel modelo = new ServersModel();
                    modelo.setServername(textfromedit(sName));
                    modelo.setServerinfo(textfromedit(sinfo));
                    modelo.setServerFlag(gettextfromedit(sFlag));
                    modelo.setServerPais(gettextfromedit(sPais));
                    modelo.setServerPosition(nuevaposicion);
                    modelo.setIsCustomServer(true);
                    servidores.add(modelo);

                    runOnUiThread(new Runnable() {
                        @Override
                        public void run() {
                            adaptador.notifyItemInserted(nuevaposicion);
                            Toasty.success(ServersActivity.this, textfromedit(sName) + " agregado correctamente" + "\n\n Nueva Posicion: " + nuevaposicion, Toast.LENGTH_SHORT, true).show();
                        }
                    });

                }
                catch (JSONException e) {
                    runOnUiThread(new Runnable() {
                        @Override
                        public void run() {
                            Toasty.error(ServersActivity.this,e.getMessage(), Toast.LENGTH_LONG, true).show();
                        }
                    });

                } catch (Exception e) {
                    runOnUiThread(new Runnable() {
                        @Override
                        public void run() {
                            Toasty.error(ServersActivity.this,e.getMessage(), Toast.LENGTH_LONG, true).show();
                        }
                    });
                }
            }
        });
    }
    
    @Override
    public void onBackPressed() {
        if (iseditando != false) {
            hidetoolsmenu();
            ServersActivity.this.iseditando = false;
            
        } else if (isbarhide) {
            barlayout.setExpanded(true);
        } else {
            super.onBackPressed();
        }
     }
    
     public interface onListLoaded {
         void onLoaded();
     }

     private String gettextfromedit(TextInputEditText edit) {
        return edit.getEditableText().toString().trim();
     }
}
