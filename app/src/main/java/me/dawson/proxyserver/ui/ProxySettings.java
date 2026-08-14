package me.dawson.proxyserver.ui;

import android.app.Activity;
import android.app.Notification.*;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Build;
import android.content.SharedPreferences;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import android.util.Config;
import android.view.View;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.CompoundButton.OnCheckedChangeListener;
import android.widget.TextView;
import android.widget.Toast;
import android.widget.ToggleButton;
import androidx.cardview.widget.CardView;
import android.widget.Button;
import com.netfreemexico.netfreemx.R;
import pl.droidsonroids.gif.GifImageView;
import android.widget.ImageView;
import android.graphics.Color;
//import com.sshbrazil.braziltunnel.util.ToastUtil;
//import cn.pedant.SweetAlert.SweetAlertDialog;
import com.netfreemexico.sshservice.config.ConfigParser;
import com.netfreemexico.sshservice.tunnel.TunnelUtils;
import android.text.Html;
import android.app.Notification;
import java.net.ProxySelector;
import me.dawson.proxyserver.core.ProxyServer;
import com.google.android.gms.ads.AdView;
import com.google.android.gms.ads.AdListener;
import com.google.android.gms.ads.AdRequest;
import me.dawson.proxyserver.core.ProxyServer;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.app.AppCompatActivity;

public class ProxySettings extends AppCompatActivity implements ServiceConnection,
		OnCheckedChangeListener {
	public static final String TAG = "ProxySettings";

	protected static final String KEY_PREFS = "proxy_pref";
	protected static final String KEY_ENABALE = "proxy_enable";
	public static final String PortDefault = "8080";

	private static int NOTIFICATION_ID = 20140701;

	private IProxyControl proxyControl = null;

	private TextView tvInfo;
	private TextView txtip;
	private TextView text_port;
	private ToggleButton cbEnable;
	private CardView cardview_wifishared;
	private AdView adsBannerView;
    private Button zonawifi, restart;
    private ImageView apagado, atras;
    private GifImageView encendido;

	@Override
	protected void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState); 
		//toastutil = new ToastUtil(this);
		setContentView(R.layout.activity_wifi);
		Toolbar mToolbar = (Toolbar) findViewById(R.id.toolbar_main);
		setSupportActionBar(mToolbar);
		//getSupportActionBar().setDisplayHomeAsUpEnabled(true);
		

		tvInfo = (TextView) findViewById(R.id.tv_info);
		cbEnable = (ToggleButton) findViewById(R.id.cb_enable1);
		cbEnable.setOnCheckedChangeListener(this);
		
		txtip = (TextView) findViewById(R.id.ipproxy);
		txtip.setText(TunnelUtils.getLocalIpAddress());
		
		text_port = (TextView) findViewById(R.id.portlayout);
		text_port.setText(PortDefault);
        zonawifi = (Button) findViewById(R.id.WiFiTetherButton);
        zonawifi.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                wifisharedhotspot();
            }
        });
        atras = (ImageView) findViewById(R.id.atras);
        atras.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });    
        
        apagado = (ImageView) findViewById(R.id.sinwifi);
		encendido = (GifImageView) findViewById(R.id.conwifi);
		/**this.cardview_wifishared = (CardView) findViewById(R.id.cardviewwifishared);
		this.cardview_wifishared.setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
                wifisharedhotspot();
            }
        });**/
		
		adsBannerView = (AdView) findViewById(R.id.adBannerSecondView);
		
		if (TunnelUtils.isNetworkOnline(this)) {
			
			adsBannerView.setAdListener(new AdListener() {
				@Override
				public void onAdLoaded() {
					if (adsBannerView != null) {
						adsBannerView.setVisibility(View.VISIBLE);
					}
				}
			});

			adsBannerView.loadAd(new AdRequest.Builder()
				.build());
		}

		Intent intent = new Intent(this, ProxyService.class);
		bindService(intent, this, Context.BIND_AUTO_CREATE);
	}

	@Override
	public void onServiceConnected(ComponentName cn, IBinder binder) {
		proxyControl = (IProxyControl) binder;
		if (proxyControl != null) {
			updateProxy();
		}
	}

	@Override
	public void onServiceDisconnected(ComponentName cn) {
		proxyControl = null;
	}

	@Override
	protected void onDestroy() {
		unbindService(this);
		super.onDestroy();
	}

	@Override
	public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
		SharedPreferences sp = getSharedPreferences(KEY_PREFS, MODE_PRIVATE);
		sp.edit().putBoolean(KEY_ENABALE, isChecked).commit();
		updateProxy();
	}

	private void updateProxy() {
		if (proxyControl == null) {
			return;
		}

		boolean isRunning = false;
		try {
			isRunning = proxyControl.isRunning();
		} catch (RemoteException e) {
			e.printStackTrace();
		}

		boolean shouldRun = getSharedPreferences(KEY_PREFS, MODE_PRIVATE)
				.getBoolean(KEY_ENABALE, false);
		if (shouldRun && !isRunning) {
			startProxy();
		} else if (!shouldRun && isRunning) {
			stopProxy();
		}

		try {
			isRunning = proxyControl.isRunning();
		} catch (RemoteException e) {
			e.printStackTrace();
		}

		if (isRunning) {
			//tvInfo.setText(R.string.proxy_on);
			cbEnable.setChecked(true);
		} else {
			//tvInfo.setText(R.string.proxy_off);
			cbEnable.setChecked(false);
		}
	}

	private void startProxy() {
		boolean started = false;
		try {
			started = proxyControl.start();
		} catch (RemoteException e) {
			e.printStackTrace();
		}

		if (!started) {
			return;
		}
        
        tvInfo.setTextColor(Color.parseColor("#2aa12b"));
        tvInfo.setText("Wi-Fi Share Activado, Estas compartiendo internet.");    
        apagado.setVisibility(View.GONE);
        encendido.setVisibility(View.VISIBLE);    
	}
	
	private void wifisharedhotspot() {
		Intent tetherSettings = new Intent();
		tetherSettings.setClassName("com.android.settings", "com.android.settings.TetherSettings");
		startActivity(tetherSettings);
	}

	private void NotificationManager(Context context, CharSequence contentTitle, CharSequence contentText, PendingIntent pendingIntent) {
	}

	private void stopProxy() {
		boolean stopped = false;

		try {
			stopped = proxyControl.stop();
		} catch (RemoteException e) {
			e.printStackTrace();
		}

		if (!stopped) {
			return;
		}
        
        tvInfo.setTextColor(Color.parseColor("#df0d0d"));
        tvInfo.setText("Wi-Fi Share DESACTIVADO, Oprime el boton para activar la funcion.");    
        
        encendido.setVisibility(View.GONE);
        apagado.setVisibility(View.VISIBLE);

		//tvInfo.setText(R.string.proxy_off);
		NotificationManager manager = (NotificationManager) getSystemService(Context.NOTIFICATION_SERVICE);
		manager.cancel(NOTIFICATION_ID);
		//Toasty.error(this, (R.string.proxy_stopped), Toast.LENGTH_SHORT, true).show();
		/*Toast.makeText(this, getResources().getString(R.string.proxy_stopped),
				Toast.LENGTH_SHORT).show();*/ 
		//toastutil.showConfusingToast("Compartir internet desactivado");
	}
}
