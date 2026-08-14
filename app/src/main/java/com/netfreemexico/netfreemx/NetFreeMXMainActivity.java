package com.netfreemexico.netfreemx;

import android.app.*;
import android.content.*;
import android.content.pm.*;
import android.content.res.*;
import android.graphics.*;
import android.net.*;
import android.os.*;
import com.netfreemexico.netfreemx.account.ObtenerTiempo2;

import static com.netfreemexico.netfreemx.util.Utils.goku;
import static com.netfreemexico.sshservice.NetFreeMXCore.pth2;
import com.netfreemexico.netfreemx.listener.ConnectionListener;
import com.netfreemexico.netfreemx.listener.OnUpdateResponse;
import androidx.annotation.NonNull;
import androidx.core.view.*;
import androidx.appcompat.app.*;
import androidx.appcompat.widget.*;
import com.netfreemexico.netfreemx.account.ActivarUser;
import com.netfreemexico.netfreemx.listener.OnResponse;
import android.telephony.TelephonyManager;
import android.util.Log;
import android.view.*;
import android.widget.*;
import com.netfreemexico.netfreemx.listener.OnResponseListener;
import com.doctoror.particlesdrawable.ParticlesView;
import com.google.android.gms.ads.*;
import com.google.android.material.navigation.NavigationView;
import com.google.android.material.snackbar.Snackbar;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.textfield.TextInputEditText;
import com.google.firebase.auth.FirebaseAuth;
import com.netfreemexico.netfreemx.account.ActualizarTiempo;
import com.netfreemexico.netfreemx.activities.*;
import com.netfreemexico.netfreemx.adapter.*;
import com.netfreemexico.netfreemx.servers.ServersActivity;
import com.netfreemexico.netfreemx.util.*;
import com.netfreemexico.netfreemx.view.TimeUtils;
import com.netfreemexico.sshservice.*;
import com.netfreemexico.sshservice.StatisticGraphData.*;
import com.netfreemexico.sshservice.config.*;
import com.netfreemexico.sshservice.logger.*;
import com.netfreemexico.sshservice.tunnel.*;
import com.netfreemexico.sshservice.tunnel.vpn.NetworksUtils;
import com.netfreemexico.sshservice.tunnel.vpn.TunnelState;
import com.netfreemexico.sshservice.util.*;
import com.squareup.picasso.Picasso;
import es.dmoral.toasty.Toasty;
import java.io.ByteArrayOutputStream;
import java.io.*;
import android.util.Base64;
import java.util.*;
import java.util.concurrent.TimeUnit;
import android.graphics.drawable.Drawable;
import java.io.InputStream;
import com.netfreemexico.netfreemx.account.ObtenerTiempoOkHttp;
import org.json.*;
import com.netfreemexico.netfreemx.account.ObtenerTiempo;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.fragment.app.DialogFragment;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.PagerAdapter;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.widget.Toolbar;
import androidx.viewpager.widget.ViewPager;
import com.google.android.play.core.appupdate.AppUpdateInfo;
import com.google.android.play.core.appupdate.AppUpdateManager;
import com.google.android.play.core.appupdate.AppUpdateManagerFactory;
import com.google.android.play.core.install.InstallStateUpdatedListener;
import com.google.android.play.core.install.model.AppUpdateType;
import com.google.android.play.core.install.model.InstallStatus;
import com.google.android.play.core.install.model.UpdateAvailability;
//import com.google.android.play.core.tasks.Task;
import com.netfreemexico.netfreemx.adapter.SpinnerAdapter;
import android.annotation.*;
import java.security.GeneralSecurityException;
import java.security.*;
import org.conscrypt.*;
import com.google.android.gms.ads.AdView;
import com.google.android.gms.ads.FullScreenContentCallback;
import com.netfreemexico.netfreemx.account.ActualizarImagen;
import android.graphics.drawable.ColorDrawable;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.messaging.FirebaseMessaging;
import androidx.annotation.NonNull;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import androidx.core.app.NotificationCompat;
import android.content.ClipboardManager;
import android.content.ClipData;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import me.dawson.proxyserver.ui.ProxySettings;
import com.google.firebase.auth.FirebaseUser;
import com.google.android.gms.auth.api.signin.GoogleSignIn;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInClient;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import pl.droidsonroids.gif.GifImageView;
import de.hdodenhof.circleimageview.CircleImageView;
import com.bumptech.glide.Glide;
import org.json.JSONException;
import org.json.JSONObject;
import com.hbisoft.pickit.PickiT;
import java.util.ArrayList;
//Import Admob Sdk
import com.google.android.gms.ads.FullScreenContentCallback;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.AdListener;
import com.google.android.gms.ads.MobileAds;
import com.google.android.gms.ads.OnUserEarnedRewardListener;
import com.google.android.gms.ads.initialization.InitializationStatus;
import com.google.android.gms.ads.initialization.OnInitializationCompleteListener;
import com.google.android.gms.ads.mediation.InitializationCompleteCallback;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.AdView;
import com.google.android.gms.ads.interstitial.InterstitialAd;
import com.google.android.gms.ads.interstitial.InterstitialAdLoadCallback;
import com.google.android.gms.ads.rewarded.RewardItem;
import com.google.android.gms.ads.rewarded.RewardedAd;
import com.google.android.gms.ads.rewarded.RewardedAdLoadCallback;

/**
 * Activity Principal
 * @author SlipkHunter
 */

public class NetFreeMXMainActivity extends BaseActivity
	implements View.OnClickListener, RadioGroup.OnCheckedChangeListener,
CompoundButton.OnCheckedChangeListener, SkStatus.StateListener, PayloadGenerator.OnDismissListener
{
	private static final String TAG = NetFreeMXMainActivity.class.getSimpleName();
	private static final String UPDATE_VIEWS = "MainUpdate";
	public static final String OPEN_LOGS = "com.speedfusion.ssh:openLogs";
	public static int UPDATE_CODE = 22;
	private static final String UPDATE_TEXT = "TextUpdate";
	AppUpdateManager appUpdateManager;
    private static final String extpng = ".png";
    private LogsAdapter mLogAdapter;
    private RecyclerView logList;
    private ViewPager vp;
    private TabLayout tabs;
	private DrawerPanelMain mDrawerPanel;
	private Settings mConfig;
	private Toolbar toolbar_main;
	private Handler mHandler;
	private LinearLayout mainLayout;
	private LinearLayout loginLayout;
	private LinearLayout proxyInputLayout;
	private LinearLayout ssl_layout;
	private TextView proxyText;
	private RadioGroup metodoConexaoRadio;
	private LinearLayout payloadLayout;
	private TextInputEditText sslEdit;
	private TextInputEditText payloadEdit;
	private SwitchCompat customPayloadSwitch;
	private Button starterButton;
	private TextView status;
	private ImageView barra1;
	private boolean mShown, mShown2;
	private ImageButton inputPwShowPass;
	private TimeUtils tutils;
	private TextInputEditText inputPwUser;
	private TextInputEditText inputPwPass;
    private AlertDialog Cargando;
    private AlertDialog RecompensaConseguida;
	
	private LinearLayout configMsgLayout;
	private TextView configMsgText;

	private ConfigUtil config;

	private Spinner serverSpinner;
	private Spinner payloadSpinner;
    private static final String[] tabTitle = {"INICIO","REGISTRO"};
	private SpinnerAdapter serverAdapter;
	private SpinnerAdapter payloadAdapter;
	//private FloatingActionButton deleteLogs;

	private ArrayList<JSONObject> serverList;
	private ArrayList<JSONObject> payloadList;
	private static final String NOTIFICATION_PERMISSION = "android.permission.POST_NOTIFICATIONS";
private static final int PERMISSION_REQUEST_CODE = 1;
	String[] countryNames={"Custom Payload","Custom SNI"};
    int flags[] = {R.drawable.tweaks, R.drawable.tweaks};

	private CustomAdapter customAdapter;
	private TextView bytes_in, bytes_out;
	private LinearLayout mButtonSet;
	private TextView mTextViewCountDown;
	//private RewardedVideoAd rewardedAd;
	private boolean mTimerEnabled;
	private CountDownTimer mBtnCountDown;
    boolean isLoading;
	private static final String AD_UNIT_ID = "ca-app-pub-3940256099942544/5224354917";
	private long ayy = 7200;
    private boolean mConnected;
	private AlertDialog dialog;
	//private boolean mTimerEnabled;
	private static final String Inters = "ca-app-pub-3940256099942544/1033173712";
	private TextView version;
	private TextView operador;
	public ParticlesView Particulas1;
	public ParticlesView Particulas2;
	public ImageView NotUpOrDown;
	private NetworksUtils net;
	public ImageView NotUpOrDown2;
	public ImageView updata;
    private ActualizarTiempo updatet;
	public ImageView downdata;
	public ImageView BotonApagado;
	public ImageView BotonMedio;
	public ImageView BotonEncendido;
    private ImageView ActualizarOnline;
    private static final int START_VPN_PROFILE = 2002;
    //private LinearLayout timer_layout;
    private AlertDialog.Builder builer;
    private SharedPreferences prefs;
    private SharedPreferences.Editor edit;
    public static int PICK_FILE = 1;
	private AlertDialog alert;
    private ImageView AppOff;
    private GifImageView AppOn;

	private TextView ok;
    private String TokenFirebase;
    private TextView OnlineHome;
	private TextView cancel;
    NotificationManager mNotificationManager;
    private TextView Operador2, AppVersion;
    private TextView UserMailHome;
    private TextView ConfigVersionText;
    //Admob Ads
    private RewardedAd mRewardedAd;
    private InterstitialAd interstitialAd;
    private InterstitialAd mInterstitialAd;
    private AdView adsBannerView;
    private LinearLayout serverslayout;
    private TextView servername, serverinfo, serverpais;
    private ImageView serverimage;

	private AlertDialog noupdate;
	private AlertDialog searchupdate;

	@Override
    protected void onCreate( Bundle savedInstanceState)
    {
        super.onCreate(savedInstanceState);
		
		Security.insertProviderAt(Conscrypt.newProvider(), 1);
        /**if (FirebaseAuth.getInstance().getCurrentUser() == null){
            startActivity(new Intent(NetFreeMXMainActivity.this, HomeActivity.class));
			finish();
        }**/

		mHandler = new Handler();
		mConfig = new Settings(this);
        prefs = mConfig.getPrefsPrivate();
        edit = prefs.edit();
		mDrawerPanel = new DrawerPanelMain(this);
		new SMSuPdater(this);
		//new TorrentDetection(this, torrentList).init();
		//inAppUp();

		Thread.setDefaultUncaughtExceptionHandler(new ExceptionHandler(this));
        
        setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_PORTRAIT); // portrait only
		
		SharedPreferences prefs = getSharedPreferences(NetFreeMXApp.PREFS_GERAL, Context.MODE_PRIVATE);

		boolean showFirstTime = prefs.getBoolean("connect_first_time", true);
		int lastVersion = prefs.getInt("last_version", 0);
		// se primeira vez
		if (showFirstTime)
        {
            SharedPreferences.Editor pEdit = prefs.edit();
            pEdit.putBoolean("connect_first_time", false);
            pEdit.apply();

			Settings.setDefaultConfig(this);
        }

		try {
			int idAtual = ConfigParser.getBuildId(this);

			if (lastVersion < idAtual) {
				SharedPreferences.Editor pEdit = prefs.edit();
				pEdit.putInt("last_version", idAtual);
				pEdit.apply();

				// se estiver atualizando
				if (!showFirstTime) {
					if (lastVersion <= 12) {
						Settings.setDefaultConfig(this);
						Settings.clearSettings(this);

						Toast.makeText(this, "Las configuraciones fueron borradas para evitar bugs",
							Toast.LENGTH_LONG).show();
					}
				}

			}
		} catch(IOException e) {}
		
		
		// set layout
		doLayout();
loadAd();
		// verifica se existe algum problema
		//SkProtect.CharlieProtect();

		// recebe local dados
		IntentFilter filter = new IntentFilter();
		filter.addAction(UPDATE_VIEWS);
		filter.addAction(OPEN_LOGS);
		filter.addAction(UPDATE_TEXT);
		MyApplication app = new MyApplication(this, NetFreeMXMainActivity.this, true, true);
		LocalBroadcastManager.getInstance(this)
			.registerReceiver(mActivityReceiver, filter);
		//STATUS
		status = (TextView) findViewById(R.id.status);
		//barra1 = (ImageView) findViewById(R.id.barra1);


		MobileAds.initialize(this); // App id
        //timer_layout = (LinearLayout) findViewById(R.id.timerLayout);
		mButtonSet = (LinearLayout) findViewById(R.id.btnAddTime);
		mButtonSet.setOnClickListener(this);
		//welcomeNotif();
        //showBoasVindas();
		setMainView();
        //PublicNotificacion(getString(R.string.app_name), "Bienvenido");
		// NotificationService.loadDataBackground(this);
      //  setMainView(prefs.getInt("LastSelectedServer", 0));
	}


    /** Interstitial Ads **/
    
    private void LoadAdInterstitial() {
		AdRequest adRequest = new AdRequest.Builder().build();
		InterstitialAd.load(this, NetFreeMXApp.ADS_UNITID_INTERSTITIAL_MAIN, adRequest,
		  new InterstitialAdLoadCallback() {
			  @Override
			  public void onAdLoaded(@NonNull InterstitialAd interstitialAd) {
				  mInterstitialAd = interstitialAd;
				  //Toast.makeText(NetFreeMXMainActivity.this, "Anuncio Cargado, Mostrando...", Toast.LENGTH_SHORT).show();
				  
				  //Log.i(TAG, "onAdLoaded");
			  }
			  
			  @Override
			  public void onAdFailedToLoad(@NonNull LoadAdError loadAdError) {
				  mInterstitialAd = null;
				  //Toast.makeText(NetFreeMXMainActivity.this, "Error al Cargar el Anuncio", Toast.LENGTH_SHORT).show();
			  }
		  });
	}
	
	private void showInterstitial() {
        if (interstitialAd != null) {
            interstitialAd.show(this);
        } else {

        }
    }
    private void loadAd() {
        AdRequest adRequest = new AdRequest.Builder().build();
        InterstitialAd.load(this, Inters, adRequest,
			new InterstitialAdLoadCallback() {
				@Override
				public void onAdLoaded(@NonNull InterstitialAd interstitialAd) {
					NetFreeMXMainActivity.this.interstitialAd = interstitialAd;
					interstitialAd.setFullScreenContentCallback(
						new FullScreenContentCallback() {
							@Override
							public void onAdDismissedFullScreenContent() {


								NetFreeMXMainActivity.this.interstitialAd = null;

							}

							@Override
							public void onAdFailedToShowFullScreenContent(AdError adError) {

								loadAd();
								NetFreeMXMainActivity.this.interstitialAd = null;
								//Log.d("TAG", "The ad failed to show.");
							}

							@Override
							public void onAdShowedFullScreenContent() {

							}
						});
				}

				@Override
				public void onAdFailedToLoad(@NonNull LoadAdError loadAdError) {
					// Handle the error
					//Log.i(TAG, loadAdError.getMessage());
					interstitialAd = null;
					String error =
						String.format(
						"domain: %s, code: %d, message: %s",
						loadAdError.getDomain(), loadAdError.getCode(), loadAdError.getMessage());
				}
			});
    }
	
    
    
    private void CargandoAd() {
        View inflate = LayoutInflater.from(NetFreeMXMainActivity.this).inflate(R.layout.anunciorecompensa, null);
		AlertDialog.Builder builer = new AlertDialog.Builder(NetFreeMXMainActivity.this); 
		builer.setView(inflate);
        Cargando = builer.create();
        Cargando.setCanceledOnTouchOutside(false);
		Cargando.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
		Cargando.getWindow().setGravity(Gravity.CENTER); 
        Cargando.show();
    }
   
    // Rewarded
    
    
          @Override
public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
    super.onRequestPermissionsResult(requestCode, permissions, grantResults);
    if (requestCode == PERMISSION_REQUEST_CODE) {
        if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
            // El permiso de notificaciones fue otorgado
            // Tu aplicación puede mostrar notificaciones
        } else {
            // El permiso de notificaciones fue denegado
            // Informa al usuario que tu aplicación no mostrará notificaciones
        }
    }
}
    
    private void loadRewardedAd() {
		AdRequest adRequest = new AdRequest.Builder().build();
		RewardedAd.load(NetFreeMXMainActivity.this, NetFreeMXApp.ADS_UNITID_REWARDED, adRequest, new RewardedAdLoadCallback() {
			@Override
			public void onAdFailedToLoad(@NonNull LoadAdError loadAdError) {
				mRewardedAd = null;
                Cargando.dismiss();
				erroloadanuncio();
                //Toast.makeText(NetFreeMXMainActivity.this, "Error al Cargar el Anuncio", Toast.LENGTH_SHORT).show();
			}
			
			@Override
			public void onAdLoaded(@NonNull RewardedAd rewardedAd) {
				mRewardedAd = rewardedAd;
                NetFreeMXMainActivity.this.isLoading = false;
                Cargando.dismiss();    
				ShowAdRewarded();
			}
		});
	}
	
	private void ShowAdRewarded() {
        boolean isactivo = prefs.getBoolean(Settings.ACTIVE_USER, false);
		if (mRewardedAd != null) {
			Activity activityContext = NetFreeMXMainActivity.this;
			mRewardedAd.show(activityContext, new OnUserEarnedRewardListener() {
				@Override
				public void onUserEarnedReward(@NonNull RewardItem rewardItem) {
					int rewardAmount = rewardItem.getAmount();
                    
				}
			});
			
			mRewardedAd.setFullScreenContentCallback(new FullScreenContentCallback() {
				@Override
				public void onAdClicked() {
					// Called when a click is recorded for an ad.
					Log.d(TAG, "Ad was clicked.");
				}
				
				@Override
				public void onAdDismissedFullScreenContent() {
					// Called when ad is dismissed.
					// Set the ad reference to null so you don't show the ad a second time.
					Log.d(TAG, "Ad dismissed fullscreen content.");
					mRewardedAd = null;
                    int ads = prefs.getInt(Settings.ADS, 0);    
                    if (!isactivo) {
                        activarusuario();  
                        return;    
                    }
                    if (ads >= 3) {
                        actualizart();
                    }
                       
				}
				
				@Override
				public void onAdFailedToShowFullScreenContent(AdError adError) {
					// Called when ad fails to show.
					Log.e(TAG, "Ad failed to show fullscreen content.");
					mRewardedAd = null;
				}
				
				@Override
				public void onAdImpression() {
					// Called when an impression is recorded for an ad.
					Log.d(TAG, "Ad recorded an impression.");
				}
				
				@Override
				public void onAdShowedFullScreenContent() {
					// Called when ad is shown.
					Log.d(TAG, "Ad showed fullscreen content.");
                    int ads = prefs.getInt(Settings.ADS, 0);
                    ads++;        
                    edit.putInt(Settings.ADS, ads);
                    edit.apply();
				}
			});
		} else {
            
        }
	}
	// End Of Rewarded
    
    
    public void RenovarAcceso() {
        View inflate = LayoutInflater.from(NetFreeMXMainActivity.this).inflate(R.layout.renovar_acceso, null);
		AlertDialog.Builder builer = new AlertDialog.Builder(NetFreeMXMainActivity.this); 
		builer.setView(inflate);
        ImageView adimg1 = inflate.findViewById(R.id.hadsImageView);
        LinearLayout reclamar = inflate.findViewById(R.id.hadsButton);
        ImageView cerrar = inflate.findViewById(R.id.hadsButton2);
        alert = builer.create(); 
		alert.setCanceledOnTouchOutside(false);
		alert.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
		alert.getWindow().setGravity(Gravity.CENTER); 
        reclamar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                
                net.loadre();
                alert.dismiss();
            }
        });
        cerrar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                alert.dismiss();
            }
        });
        alert.show();
    }
    

	/**
	 * Layout
	 */
	
	private String VersionName() {
        PackageInfo pinfo = Utils.getAppInfo(NetFreeMXMainActivity.this);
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
    
    private void doLayout() {
		setContentView(R.layout.activity_main_drawer);
if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU && checkSelfPermission(NOTIFICATION_PERMISSION) != PackageManager.PERMISSION_GRANTED) {
        requestPermissions(new String[]{NOTIFICATION_PERMISSION}, PERMISSION_REQUEST_CODE);}
		
		toolbar_main = (Toolbar) findViewById(R.id.toolbar_main);
		
		mDrawerPanel.setDrawer(toolbar_main);
		setSupportActionBar(toolbar_main);
        config = new ConfigUtil(this);
		TelephonyManager telephonyManager = ((TelephonyManager) getApplicationContext().getSystemService(Context.TELEPHONY_SERVICE));
		String SimOperador = telephonyManager.getSimOperatorName();
		String SimRegion = telephonyManager.getSimCountryIso();
		mTextViewCountDown = (TextView) findViewById(R.id.tvTimeRemainingd);
		tutils = new TimeUtils(this, this, mTextViewCountDown);
		tutils.resumeTime();
      //  OnlineHome = (TextView) findViewById(R.id.textonlinehome);
        UserMailHome = (TextView) findViewById(R.id.userEmail1);
        String login_type_home = mConfig.getPrivString(Settings.LOGIN_TYPE);
        String MailUser = mConfig.getPrivString(Settings.CORREO_ELECTRONICO);
		net = new NetworksUtils(this, this);
        UserMailHome.setText(MailUser);
        serverslayout = findViewById(R.id.linear_main);
        servername = findViewById(R.id.server_namemain);
        serverinfo = findViewById(R.id.server_infomain);
        serverpais = findViewById(R.id.server_paismain);
        serverimage = findViewById(R.id.server_imagemain);
      /*  ActualizarOnline = (ImageView) findViewById(R.id.btnRefrescar);
        ActualizarOnline.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Animation animation = AnimationUtils.loadAnimation(NetFreeMXMainActivity.this, R.anim.rotateimage);
                    ActualizarOnline.startAnimation(animation);    
                refreshUsersOnline();
            }
        });*/
        serverslayout.setOnClickListener(this);
		//operador = (TextView) findViewById(R.id.operador);
	//	operador.setText(SimOperador);
      //  Operador2 = (TextView) findViewById(R.id.operadorregion);
		//Operador2.setText(SimRegion);
        AppVersion = (TextView) findViewById(R.id.config_version_app);
        AppVersion.setText("v APP. " + VersionName());
        updatet = new ActualizarTiempo(this, NetFreeMXMainActivity.this);
		//Particulas1 = (ParticlesView) findViewById(R.id.particulas1);
		//Particulas2 = (ParticlesView) findViewById(R.id.particulas2);
		NotUpOrDown = (ImageView) findViewById(R.id.nubenullu);
		updata = (ImageView) findViewById(R.id.nubeu);
		downdata = (ImageView) findViewById(R.id.nubed);
		NotUpOrDown2 = (ImageView) findViewById(R.id.nubenulld);
		BotonApagado = (ImageView) findViewById(R.id.btnapagado);
		BotonMedio = (ImageView) findViewById(R.id.btnmedio);
		BotonEncendido = (ImageView) findViewById(R.id.btnprendido);
		// AppOff = (ImageView) findViewById(R.id.MiImagen);
     //   AppOn = (GifImageView) findViewById(R.id.logoon);
		// set ADS
		adsBannerView = (AdView) findViewById(R.id.adBannerMainView);
        ConfigVersionText = findViewById(R.id.config_version_info);
        ConfigVersionText.setText(config.getVersion());
		
		if (TunnelUtils.isNetworkOnline(NetFreeMXMainActivity.this)) {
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
		
		
		
		mainLayout = (LinearLayout) findViewById(R.id.activity_mainLinearLayout);
		loginLayout = (LinearLayout) findViewById(R.id.activity_mainInputPasswordLayout);
		starterButton = (Button) findViewById(R.id.activity_starterButtonMain);

		((TextView) findViewById(R.id.activity_mainAutorText))
			.setOnClickListener(this);

      
        final SharedPreferences prefs = mConfig.getPrefsPrivate();
        SharedPreferences.Editor edit = prefs.edit();
		final SharedPreferences sPrefs = mConfig.getPrefsPrivate();
        sPrefs.edit().putBoolean(Settings.PROXY_USAR_DEFAULT_PAYLOAD, false).apply();
		sPrefs.edit().putInt(Settings.TUNNELTYPE_KEY, Settings.bTUNNEL_TYPE_SSH_DIRECT).apply();
		updateConfig(true);

		starterButton.setOnClickListener(this);
		
		bytes_in = (TextView) findViewById (R.id.bytes_in);
		bytes_out = (TextView) findViewById (R.id.bytes_out);
		
		loadAd();
	
		// fix bugs
		if (mConfig.getPrefsPrivate().getBoolean(Settings.CONFIG_PROTEGER_KEY, false)) {
			if (mConfig.getPrefsPrivate().getBoolean(Settings.CONFIG_INPUT_PASSWORD_KEY, false)) {
				inputPwUser.setText(mConfig.getPrivString(Settings.USUARIO_KEY));
				inputPwPass.setText(mConfig.getPrivString(Settings.SENHA_KEY));
			}
		}
        
        
        edit.putBoolean(Settings.PROXY_USAR_DEFAULT_PAYLOAD, !true);
       
        
        doTabs();
	}


    
    private void updatetexttime(String error) {
        if (!error.isEmpty()) {
            mTextViewCountDown.setText(error);
            return;
        }
        int dias = prefs.getInt(Settings.DIAS_RESTANTES, 0);
        mTextViewCountDown.setText("Restante: " + dias + " dias");
    }
    
    private void actualizartiempo3(boolean is) {
        ProgressDialog dialog = new ProgressDialog(this, R.style.MyProgressDialog);
        dialog.setMessage("Actualizando tiempo");
        if (is) {
            dialog.show();
        }
        ObtenerTiempo2 tiempo = new ObtenerTiempo2(this, NetFreeMXMainActivity.this);
        tiempo.obtener();
        tiempo.setlistener(new ConnectionListener() {
            @Override
            public void onSuccess(int dias, String fecha) {
                if (is) {
                    dialog.dismiss();
                }
                edit.putString(Settings.FECHA_RESTANTE, fecha); 
                edit.putInt(Settings.DIAS_RESTANTES, dias);
                edit.apply();
                updatetexttime("");
            }
            @Override
            public void onException(String error) {
                if (is) {
                    dialog.dismiss();
                }    
                Toasty.error(NetFreeMXMainActivity.this, error, 1, true).show();
            }
            @Override
            public void onError(String error) {
                updatetexttime(error);
            }
            @Override
            public void onNotActive(String message) {
                updatetexttime("Usuario no activado");    
                View layout = findViewById(android.R.id.content);
                Snackbar snackbar = Snackbar.make(layout, message, Snackbar.LENGTH_LONG);
                snackbar.setAction("ACTIVAR USUARIO", new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        loadRewardedAd();
                    }
                });    
                snackbar.show();
                        
            }
            @Override
            public void onExpired(String message) {
                
            }
            @Override
            public void onUpdating(String message) {
                updatetexttime(message);
            }        
                    
        });
    }
    
    private void actualizartiempo2(boolean is) {
        ProgressDialog dialog = new ProgressDialog(this, R.style.MyProgressDialog);
        dialog.setMessage("Actualizando tiempo");
        if (is) {
            dialog.show();
        }
        ObtenerTiempoOkHttp tiempo = new ObtenerTiempoOkHttp(this, NetFreeMXMainActivity.this);
        tiempo.obtener(new OnResponse() {
            @Override
            public void onSuccess(int dias, String fecha) {
                if (is) {
                    dialog.dismiss();
                }
                edit.putString(Settings.FECHA_RESTANTE, fecha); 
                edit.putInt(Settings.DIAS_RESTANTES, dias);
                edit.apply();
                updatetexttime("");
            }
            @Override
            public void onException(String error) {
                if (is) {
                    dialog.dismiss();
                }    
                Toasty.error(NetFreeMXMainActivity.this, error, 1, true).show();
            }
            @Override
            public void onError(String error) {
                updatetexttime(error);
            }
            @Override
            public void onNotActive(String message) {
                View layout = findViewById(android.R.id.content);
                Snackbar snackbar = Snackbar.make(layout, message, Snackbar.LENGTH_LONG);
                snackbar.setAction("ACTIVAR USUARIO", new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        loadRewardedAd();
                    }
                });    
                snackbar.show();
                        
            }
        });
    }
    
    private void activarusuario() {
        ProgressDialog dialog = new ProgressDialog(this, R.style.MyProgressDialog);
        dialog.setMessage("Activando usuario");
        dialog.show();
        ActivarUser user = new ActivarUser(this, NetFreeMXMainActivity.this);
        user.activar(new OnResponseListener() {
            @Override
            public void onSuccess(String result) {
                dialog.dismiss();    
                edit.putBoolean(Settings.ACTIVE_USER, true);
                edit.apply();
                Toasty.success(NetFreeMXMainActivity.this, result, 1, true).show();
                actualizartiempo3(true);
            }
            @Override
            public void onError(String error) {
                dialog.dismiss();    
                Toasty.error(NetFreeMXMainActivity.this, error, 1, true).show();
            }
        });
    }
	
	private void setupSSL(){
		
		//setupSSH(); // fix bug
			
		SharedPreferences prefs = mConfig.getPrefsPrivate();
		prefs.edit().putInt(Settings.TUNNELTYPE_KEY, Settings.bTUNNEL_TYPE_SSH_SSL).apply();

		SharedPreferences.Editor edit = prefs.edit();
		edit.putString(Settings.SERVIDOR_PORTA_KEY, "443").apply();
			
	}

	

    @Override
    public void onCheckedChanged(CompoundButton p1, boolean p2) {
    }
    private void actualizart() {
        ProgressDialog dialog = new ProgressDialog(this, R.style.MyProgressDialog);
        dialog.setMessage("Agregando Tiempo");
        dialog.show();
        ActualizarTiempo actualizar = new ActualizarTiempo(this, NetFreeMXMainActivity.this);
        actualizar.actualizar(new OnUpdateResponse() {
            @Override
            public void onSuccess(String result) {
                dialog.dismiss();
                Toasty.success(NetFreeMXMainActivity.this, result, 1, true).show();
                actualizartiempo3(true);
                edit.putInt(Settings.ADS, 0);
                edit.apply();        
            }
            @Override
            public void onError(String error) {
                dialog.dismiss();    
                Toasty.error(NetFreeMXMainActivity.this, error, 1, true).show();
            }
            @Override
            public void onLimitReached(String error)  {
                dialog.dismiss();    
                Toasty.error(NetFreeMXMainActivity.this, error, 1, true).show();
                edit.putInt(Settings.ADS, 0);
                edit.apply(); 
            }
        });
    }
	
	public class DrawerPanelMain
	implements NavigationView.OnNavigationItemSelectedListener
	{
		private AppCompatActivity mActivity;

		public DrawerPanelMain(AppCompatActivity activity) {
			mActivity = activity;
		}


		private DrawerLayout drawerLayout;
		private ActionBarDrawerToggle toggle;
        private CircleImageView UserImageView;
        private String login_type;
        private TextView LoadUserName;
        private String NameUserG;
        private String ImageUrl;
        private String MailUser;

		public void setDrawer(Toolbar toolbar) {
			NavigationView drawerNavigationView = (NavigationView) mActivity.findViewById(R.id.drawerNavigationView);
			drawerLayout = (DrawerLayout) mActivity.findViewById(R.id.drawerLayoutMain);

			// set drawer
			toggle = new ActionBarDrawerToggle(mActivity,
											   drawerLayout, toolbar, R.string.open, R.string.cancel);

			drawerLayout.setDrawerListener(toggle);

			toggle.syncState();

			// set navigation view
			drawerNavigationView.setNavigationItemSelectedListener(this);
            View view = drawerNavigationView.getHeaderView(0);
            // set app info
			PackageInfo pinfo = Utils.getAppInfo(mActivity);
			if (pinfo != null) {
				String version_nome = pinfo.versionName;
				int version_code = pinfo.versionCode;
				String header_text = String.format("v. %s (%d)", version_nome, version_code);

				TextView app_info_text = view.findViewById(R.id.nav_headerAppVersion);
				app_info_text.setText(header_text);
			}
            
            LoadUserName = view.findViewById(R.id.userhomeName);
            UserImageView = view.findViewById(R.id.userImage1);
            LoadUserName.setText("FREE");
            UserImageView.setImageResource(R.drawable.ap);
            
            
		}

		public ActionBarDrawerToggle getToogle() {
			return toggle;
		}

		public DrawerLayout getDrawerLayout() {
			return drawerLayout;
		}

		@Override
		public boolean onNavigationItemSelected( MenuItem item) {
			int id = item.getItemId();

			switch(id)
			{

				case R.id.update:
					loading();
					updateConfig(false);
					drawerLayout.closeDrawers();
					break;

				case R.id.miPhoneConfg:
					PackageInfo app_info = Utils.getAppInfo(mActivity);
					if (app_info != null) {
						String aparelho_marca = Build.BRAND.toUpperCase();

						if (aparelho_marca.equals("SAMSUNG") || aparelho_marca.equals("HUAWEY")) {
							Toast.makeText(mActivity, R.string.error_no_supported, Toast.LENGTH_SHORT)
								.show();
						}
						else {
							try {
								Intent in = new Intent(Intent.ACTION_MAIN);
								in.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
								in.setClassName("com.android.settings", "com.android.settings.RadioInfo");
								mActivity.startActivity(in);
							} catch(Exception e) {
								Toast.makeText(mActivity, R.string.error_no_supported, Toast.LENGTH_SHORT)
									.show();
							}
						}
					}
					break;

				case R.id.miSettings:
					Intent intent = new Intent(mActivity, ConfigGeralActivity.class);
					intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
					mActivity.startActivity(intent);
					break;
                    
                case R.id.wifishare:
                      Intent wifi = new Intent(NetFreeMXMainActivity.this, ProxySettings.class);
					  //intent.setFlags(Intent.FLAG_ACTIVITY_NO_ANIMATION);
					  startActivity(wifi);
                      break;  

				case R.id.fb:
					String url = "https://t.me/internet_panda";
					Intent intent3 = new Intent(Intent.ACTION_VIEW, Uri.parse(url));
					intent3.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
					mActivity.startActivity(Intent.createChooser(intent3, mActivity.getText(R.string.open_with)));
					break;
                    
                case R.id.fb_group:
                    String url2 = "https://t.me/iPANDAX";
                    Intent intent4 = new Intent(Intent.ACTION_VIEW, Uri.parse(url2));
                    intent4.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                    mActivity.startActivity(Intent.createChooser(intent4, mActivity.getText(R.string.open_with)));
					break;
               /* case R.id.tutoriales:
                    Intent tuto = new Intent(NetFreeMXMainActivity.this, TutorialesActivity.class);
					//intent.setFlags(Intent.FLAG_ACTIVITY_NO_ANIMATION);
					startActivity(tuto);
                    break; */
                case R.id.group_telegram:
                    String url3 = "https://t.me/GRUPOiNET";
                    Intent intent5 = new Intent(Intent.ACTION_VIEW, Uri.parse(url3));
                    intent5.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                    mActivity.startActivity(Intent.createChooser(intent5, mActivity.getText(R.string.open_with)));
					break;
                    
              /*  case R.id.serverstatus:
                    Intent sstatus = new Intent(NetFreeMXMainActivity.this, ServerStatusActivity.class);
					//intent.setFlags(Intent.FLAG_ACTIVITY_NO_ANIMATION);
					startActivity(sstatus);
                    break;*/

				case R.id.miSendFeedback:
					if (false && Build.VERSION.SDK_INT >= Build.VERSION_CODES.ICE_CREAM_SANDWICH) {
						try {
							GoogleFeedbackUtils.bindFeedback(mActivity);
						} catch (Exception e) {
							Toast.makeText(mActivity, "No disponible en su dispositivo", Toast.LENGTH_SHORT)
								.show();
							SkStatus.logDebug("Error: " + e.getMessage());
						}
					}
					else {
						Intent email = new Intent(Intent.ACTION_SEND);  
						email.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK);

						email.putExtra(Intent.EXTRA_EMAIL, new String[]{"hanselrip@gmail.com"});
						email.putExtra(Intent.EXTRA_SUBJECT, "MM TH VPN- " + mActivity.getString(R.string.feedback));
						//email.putExtra(Intent.EXTRA_TEXT, "");  

						//need this to prompts email client only  
						email.setType("message/rfc822");  

						mActivity.startActivity(Intent.createChooser(email, "Choose an Email client:"));
					}
					break;

				case R.id.miAbout:
					if (drawerLayout.isDrawerOpen(GravityCompat.START)) {
						drawerLayout.closeDrawers();
					}
					Intent aboutIntent = new Intent(mActivity, AboutActivity.class);
					mActivity.startActivity(aboutIntent);
					break;
			}

			return true;
		}

	}

	private void newUpdateDialog(final String result) throws GeneralSecurityException, JSONException{

		String json_data = AESCrypt.decrypt(goku, result);
		String notes = new JSONObject(json_data).getString("ReleaseNotes");
		LayoutInflater inflater = (LayoutInflater) getSystemService(Context.LAYOUT_INFLATER_SERVICE);
		View inflate = inflater.inflate(R.layout.nueva_actualizacion, null);
		AlertDialog.Builder builer = new AlertDialog.Builder(this);
		builer.setView(inflate);
		TextView texto = inflate.findViewById(R.id.textonotas);
		texto.setText(notes);
		ImageView no = inflate.findViewById(R.id.hadsButton2);
		LinearLayout si = inflate.findViewById(R.id.hadsButton1);
		AlertDialog alert = builer.create();
		alert.setCanceledOnTouchOutside(false);
		alert.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
		alert.getWindow().setGravity(Gravity.NO_GRAVITY);

		alert.show();
		si.setOnClickListener(new View.OnClickListener() {

			@Override
			public void onClick(View v)
			{
				// TODO: Implement this method
				try
				{
					File file = new File(getFilesDir(), pth2);
					OutputStream out = new FileOutputStream(file);
					out.write(result.getBytes());
					out.flush();
					out.close();
					restart_app();
				}
				catch (Exception e)
				{
					e.printStackTrace();
				}

			}});

		no.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View v) {
				if (alert != null) {
					alert.dismiss();
				}

			}
		});
		alert.show();





	}

	private void noUpdateDialog(){

		LayoutInflater inflater = (LayoutInflater) getSystemService(Context.LAYOUT_INFLATER_SERVICE);
		View inflate = inflater.inflate(R.layout.no_actualizacion, null);
		AlertDialog.Builder builer = new AlertDialog.Builder(this);
		builer.setView(inflate);
		ImageView no = inflate.findViewById(R.id.hadsButton2);
		noupdate = builer.create();
		noupdate.setCanceledOnTouchOutside(false);
		noupdate.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
		noupdate.getWindow().setGravity(Gravity.NO_GRAVITY);
		noupdate.show();
		no.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View v) {

				{

					if (noupdate != null){
						noupdate.dismiss();
					}else{
						noupdate.dismiss();
					}

				}

			}});




	}
    
    public void doTabs() {
		LinearLayoutManager layoutManager = new LinearLayoutManager(this);
		//deleteLogs = (FloatingActionButton)findViewById(R.id.delete_log);
		mLogAdapter = new LogsAdapter(layoutManager,this);
		logList = (RecyclerView) findViewById(R.id.recyclerLog);
		logList.setAdapter(mLogAdapter);
		logList.setLayoutManager(layoutManager);
		mLogAdapter.scrollToLastPosition();
		vp = (ViewPager)findViewById(R.id.viewpager);
		tabs = (TabLayout)findViewById(R.id.tablayout);
		vp.setAdapter(new MyAdapter(Arrays.asList(tabTitle)));
		vp.setOffscreenPageLimit(2);
		tabs.setTabMode(TabLayout.MODE_FIXED);
		tabs.setTabGravity(TabLayout.GRAVITY_FILL);
		tabs.setupWithViewPager(vp);

	} 
        
    public class MyAdapter extends PagerAdapter
    {

        @Override
        public int getCount()
        {
            // TODO: Implement this method
            return 2;
        }

        @Override
        public boolean isViewFromObject(View p1, Object p2)
        {
            // TODO: Implement this method
            return p1 == p2;
        }

        @Override
        public Object instantiateItem(ViewGroup container, int position)
        {
            int[] ids = new int[]{R.id.tab1, R.id.tab2};
            int id = 0;
            id = ids[position];
            // TODO: Implement this method
            return findViewById(id);
        }

        @Override
        public CharSequence getPageTitle(int position)
        {
            // TODO: Implement this method
            return titles.get(position);
        }

        private List<String> titles;
        public MyAdapter(List<String> str)
        {
            titles = str;
        }
	}
    
    private void refreshUsersOnline() {
        String url = prefs.getString(Settings.USERS_ONLINE_URL, "");
        UsersOnline UsuariosOnline = new UsersOnline(url, OnlineHome, NetFreeMXMainActivity.this);
        UsuariosOnline.Verificar();
    }

	private void updateConfig(final boolean isOnCreate) {
		new ConfigUpdate(this, new ConfigUpdate.OnUpdateListener() {
			@Override
			public void onUpdateListener(String result) {
				try {
					if (!result.contains("Error al obtener datos")) {
						String json_data = AESCrypt.decrypt(goku, result);
						if (isNewVersion(json_data)) {
							newUpdateDialog(result);
						} else {
							if (!isOnCreate) {
								searchupdate.dismiss();
								noUpdateDialog();
							}
						}
					} else if(result.contains("Error al obtener datos") && !isOnCreate){
						searchupdate.dismiss();
						errorUpdateDialog(result);
					}
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		}).start(isOnCreate);
	}

	private boolean isNewVersion(String result) {
		try {
			String current = config.getVersion();
			String update = new JSONObject(result).getString("Version");
			return config.versionCompare(update, current);
		} catch (JSONException e) {
			e.printStackTrace();
		}
		return false;
	}


	private void loading(){



		LayoutInflater inflater = (LayoutInflater) getSystemService(Context.LAYOUT_INFLATER_SERVICE);
		View inflate = inflater.inflate(R.layout.buscando_actualizacion, null);
		AlertDialog.Builder builer = new AlertDialog.Builder(this);
		builer.setView(inflate);
		searchupdate = builer.create();
		searchupdate.setCanceledOnTouchOutside(false);
		searchupdate.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
		searchupdate.getWindow().setGravity(Gravity.NO_GRAVITY);
		searchupdate.show();


	}

	private void errorUpdateDialog(String error){

		LayoutInflater inflater = (LayoutInflater) getSystemService(Context.LAYOUT_INFLATER_SERVICE);
		View inflate = inflater.inflate(R.layout.errorupdate, null);
		AlertDialog.Builder builer = new AlertDialog.Builder(this);
		builer.setView(inflate);
		ImageView no = inflate.findViewById(R.id.hadsButton2);
		AlertDialog errorupdate;
		errorupdate = builer.create();
		errorupdate.setCanceledOnTouchOutside(false);
		errorupdate.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
		errorupdate.getWindow().setGravity(Gravity.NO_GRAVITY);
		errorupdate.show();
		no.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View v) {

				{
					if (errorupdate != null){
						errorupdate.dismiss();
					}

				}

			}});




	}


	private void erroloadanuncio(){

		LayoutInflater inflater = (LayoutInflater) getSystemService(Context.LAYOUT_INFLATER_SERVICE);
		View inflate = inflater.inflate(R.layout.erroranuncio, null);
		AlertDialog.Builder builer = new AlertDialog.Builder(this);
		builer.setView(inflate);
		ImageView no = inflate.findViewById(R.id.hadsButton2);
		AlertDialog errorad;
		errorad = builer.create();
		errorad.setCanceledOnTouchOutside(false);
		errorad.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
		errorad.getWindow().setGravity(Gravity.NO_GRAVITY);
		errorad.show();
		no.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View v) {

				{
					if (errorad != null){
						errorad.dismiss();
					}

				}

			}});




	}

	private void restart_app() {
		this.startActivity(this.getIntent());
        this.finish();
        this.overridePendingTransition(0, 0);
	}
	/**
	 * Tunnel SSH
	 */

	public void startOrStopTunnel(Activity activity) {
		if (SkStatus.isTunnelActive()) {
            SharedPreferences prefs = mConfig.getPrefsPrivate();
			TunnelManagerHelper.stopNetFreeMX(activity);
		}
		else {
			launchVPN();
		}
	}

	private void launchVPN() {
		Intent intent = VpnService.prepare(this);

        if (intent != null) {
            SkStatus.updateStateString("USER_VPN_PERMISSION", "", R.string.state_user_vpn_permission,
									   ConnectionStatus.LEVEL_WAITING_FOR_USER_INPUT);
            // Start the query
            try {
                startActivityForResult(intent, START_VPN_PROFILE);
            } catch (ActivityNotFoundException ane) {
                SkStatus.logError(R.string.no_vpn_support_image);
            }
        } else {
            onActivityResult(START_VPN_PROFILE, Activity.RESULT_OK, null);
        }
    }

	@Override
	protected void onActivityResult(int requestCode, int resultCode, Intent data) {
		super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == PICK_FILE)
        {
            if (resultCode == RESULT_OK) {
                try {
                    Uri uri = data.getData();
                ///    String intentData = importer(uri);
                    //String cipter = AESCrypt.decrypt(ConfigUtil.PASSWORD, intentData);
                    File file = new File(getFilesDir(), "Iusacel.png");
                    OutputStream out = new FileOutputStream(file);
               //     out.write(intentData.getBytes());
                    out.flush();
                    out.close();
                    restart_app();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }
		if (requestCode == START_VPN_PROFILE) {
            if (resultCode == Activity.RESULT_OK) {
				SharedPreferences prefs = mConfig.getPrefsPrivate();

				if (!TunnelUtils.isNetworkOnline(this)) {
					Toast.makeText(this, "No Internet Connection", Toast.LENGTH_SHORT).show();
				} else
					TunnelManagerHelper.startNetFreeMX(this);
			}
		}}


	public void setStarterButton(Button starterButton, Activity activity) {
        new Thread(new Runnable() {
            @Override
            public void run() {
                
            }
        }).start();
        
        
		String state = SkStatus.getLastState();
		boolean isRunning = SkStatus.isTunnelActive();

		if (starterButton != null) {
			int resId;
			
			SharedPreferences prefsPrivate = new Settings(activity).getPrefsPrivate();

			if (ConfigParser.isValidadeExpirou(prefsPrivate
					.getLong(Settings.CONFIG_VALIDADE_KEY, 0))) {
				resId = R.string.expired;
				starterButton.setEnabled(false);

				if (isRunning) {
					startOrStopTunnel(activity);
				}
			}
			else if (prefsPrivate.getBoolean(Settings.BLOQUEAR_ROOT_KEY, false) &&
					ConfigParser.isDeviceRooted(activity)) {
			   resId = R.string.blocked;
			   starterButton.setEnabled(false);
			   
			   Toast.makeText(activity, R.string.error_root_detected, Toast.LENGTH_SHORT)
					.show();

			   if (isRunning) {
				   startOrStopTunnel(activity);
			   }
			}
			else if (SkStatus.SSH_INICIANDO.equals(state)) {
				resId = R.string.stop;
				starterButton.setEnabled(false);
				BotonApagado.setVisibility(View.GONE);
                showInterstitial();
				BotonMedio.setVisibility(View.VISIBLE);
				BotonEncendido.setVisibility(View.GONE);
				//start();
			}
			else if (SkStatus.SSH_PARANDO.equals(state)) {
				resId = R.string.state_stopping;
				starterButton.setEnabled(false);
				BotonApagado.setVisibility(View.GONE);
				BotonMedio.setVisibility(View.VISIBLE);
				BotonEncendido.setVisibility(View.GONE);
			}else if (SkStatus.SSH_DESCONECTADO.equals(state)){
				resId = R.string.start;
				starterButton.setEnabled(true);
                serverslayout.setEnabled(true);
             //   AppOn.setVisibility(View.GONE);
              //  AppOff.setVisibility(View.VISIBLE);
				updata.setVisibility(View.GONE);
				downdata.setVisibility(View.GONE);
                loadAd();
				BotonMedio.setVisibility(View.GONE);
				BotonApagado.setVisibility(View.VISIBLE);
				//Particulas2.setVisibility(View.GONE);
				//Particulas1.setVisibility(View.VISIBLE);
				NotUpOrDown.setVisibility(View.VISIBLE);
				NotUpOrDown2.setVisibility(View.VISIBLE);
				//stop();
                //timer_layout.setVisibility(View.VISIBLE);
                
			} else {
				resId = isRunning ? R.string.stop : R.string.start;
				starterButton.setEnabled(true);
			}

			starterButton.setText(resId);
		}
	}

	@Override
    public void onPostCreate(Bundle savedInstanceState, PersistableBundle persistentState) {
        super.onPostCreate(savedInstanceState, persistentState);
        if (mDrawerPanel.getToogle() != null)
			mDrawerPanel.getToogle().syncState();
    }

    @Override
    public void onConfigurationChanged(Configuration newConfig) {
        super.onConfigurationChanged(newConfig);
        if (mDrawerPanel.getToogle() != null)
			mDrawerPanel.getToogle().onConfigurationChanged(newConfig);
    }
	
	private boolean isMostrarSenha = false;
	
	@Override
	public void onClick(View p1)
	{
		SharedPreferences prefs = mConfig.getPrefsPrivate();

		switch (p1.getId()) {
			case R.id.activity_starterButtonMain:
                if (TunnelUtils.isNetworkOnline(NetFreeMXMainActivity.this)) {
                    startOrStopTunnel(NetFreeMXMainActivity.this);
                    loadAd();
                    //doSaveData();
		    		loadServerData();
			    	//saveSpinner();
    				mShown = false;
		    		mShown2 = false;
                } else {
                    Toasty.error(NetFreeMXMainActivity.this, "No hay Conexion a internet", Toast.LENGTH_SHORT, true).show();
                }
				

				break;
                
            case R.id.btnAddTime:
                RenovarAcceso();
				break;    

			case R.id.activity_mainAutorText:
				String url = "http://t.me/mrx470";
				Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(url));
				intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
				startActivity(Intent.createChooser(intent, getText(R.string.open_with)));
				break;
            
            case R.id.linear_main:
                Intent intentservers = new Intent(this, ServersActivity.class);
                startActivity(intentservers);
                break;
		}
	}

	@Override
	public void onCheckedChanged(RadioGroup p1, int p2)
	{
	}

	@Override
	public void updateState(final String state, String msg, int localizedResId, final ConnectionStatus level, Intent intent)
	{
		mHandler.post(new Runnable() {
			@Override
			public void run() {
                setStarterButton(starterButton, NetFreeMXMainActivity.this);    
				//doUpdateLayout();
				if (SkStatus.isTunnelActive()){

					if (level.equals(ConnectionStatus.LEVEL_CONNECTED)){
						if (!mShown){
							//Toast.makeText(NetFreeMXMainActivity.this,"Conectado",Toast.LENGTH_SHORT).show();
							//toastText("NetFree MX Conectado");
							mShown = true;
						}
                    //    AppOff.setVisibility(View.GONE);
                   //     AppOn.setVisibility(View.VISIBLE);        
						status.setText(R.string.state_connected);
						status.setTextColor(Color.parseColor("#04D000"));
					//	Particulas1.setVisibility(View.GONE);
						//Particulas2.setVisibility(View.VISIBLE);
						NotUpOrDown.setVisibility(View.GONE);
						NotUpOrDown2.setVisibility(View.GONE);
						updata.setVisibility(View.VISIBLE);
						downdata.setVisibility(View.VISIBLE);
						BotonApagado.setVisibility(View.GONE);
						BotonMedio.setVisibility(View.GONE);
						BotonEncendido.setVisibility(View.VISIBLE);
						tutils.start();
                            
                        //loadAd();
                        Handler handler = new Handler();
                        handler.postDelayed(new Runnable() {
                            @Override
                            public void run() {

                            }
                        }, 3000);
                            

						//timer_layout.setVisibility(View.VISIBLE);

					}
					if(level.equals(ConnectionStatus.LEVEL_NOTCONNECTED)){

						status.setText(R.string.state_disconnected);
						updata.setVisibility(View.GONE);
						downdata.setVisibility(View.GONE);
						BotonMedio.setVisibility(View.GONE);
						BotonEncendido.setVisibility(View.GONE);

					}
					if(level.equals(ConnectionStatus.LEVEL_CONNECTING_SERVER_REPLIED)){
						status.setText( R.string.state_auth);

					}
					if(level.equals(ConnectionStatus.LEVEL_CONNECTING_NO_SERVER_REPLY_YET)){
						status.setText(R.string.state_connecting);
						status.setTextColor(Color.parseColor("#ff00c5d6"));

					}

				}
				if(level.equals(ConnectionStatus.UNKNOWN_LEVEL)){
					if (!mShown2){
						//Toast.makeText(NetFreeMXMainActivity.this,"NetFree MX Desconectado",Toast.LENGTH_SHORT).show();
						mShown2 = true;
					}
					tutils.stop();
					status.setText(R.string.state_disconnected);
					status.setTextColor(Color.parseColor("#FFFF0000"));

				}

				if(level.equals(ConnectionStatus.LEVEL_NONETWORK)){
					status.setText(R.string.state_nonetwork);
					status.setTextColor(Color.parseColor("#FD1C0D"));
				}
				if(level.equals(ConnectionStatus.LEVEL_AUTH_FAILED)){
					status.setText(R.string.state_auth_failed);

				}
			}

		});
		
		switch (state) {
			case SkStatus.SSH_CONECTADO:
				// carrega ads banner
				if (adsBannerView != null && TunnelUtils.isNetworkOnline(NetFreeMXMainActivity.this)) {
					adsBannerView.setAdListener(new AdListener() {
							@Override
							public void onAdLoaded() {
								if (adsBannerView != null && !isFinishing()) {
									adsBannerView.setVisibility(View.VISIBLE);
								}
							}
						});

				}
                //

				break;
		}
	}

	/**
	 * Recebe locais Broadcast
	 */
    
	 
	private int mainposition() {
        SharedPreferences prefs = mConfig.getPrefsPrivate();
        return prefs.getInt("LastSelectedServer", 0);
    }

	// loadserverdata

	private void loadServerData() {
		try {
			SharedPreferences prefs = mConfig.getPrefsPrivate();
            SharedPreferences.Editor edit = prefs.edit();
			int pos1 = mainposition();
            String ssh_server = config.getServersArray().getJSONObject(pos1).getString("ServerIP");
            String remote_proxy = config.getServersArray().getJSONObject(pos1).getString("ProxyIP");
            String proxy_port = config.getServersArray().getJSONObject(pos1).getString("ProxyPort");
            String ssh_user = config.getServersArray().getJSONObject(pos1).getString("ServerUser");
            String ssh_password = config.getServersArray().getJSONObject(pos1).getString("ServerPass");
            String ssh_port = config.getServersArray().getJSONObject(pos1).getString("ServerPort");
            String ssl_port = config.getServersArray().getJSONObject(pos1).getString("SSLPort");
            String payload = config.getServersArray().getJSONObject(pos1).getString("Payload");
            String sni = config.getServersArray().getJSONObject(pos1).getString("SNI");
            String chaveKey = config.getServersArray().getJSONObject(pos1).getString("Slowchave");
            String serverNameKey = config.getServersArray().getJSONObject(pos1).getString("Nameserver");
            String dnsKey = config.getServersArray().getJSONObject(pos1).getString("Slowdns");
            String udpserver = config.getServersArray().getJSONObject(pos1).getString("udpserver");
            String udpauth = config.getServersArray().getJSONObject(pos1).getString("udpauth");
            String udpobfs = config.getServersArray().getJSONObject(pos1).getString("udpobfs");
            String udpbuffer = config.getServersArray().getJSONObject(pos1).getString("udpbuffer");
            String udpdown = config.getServersArray().getJSONObject(pos1).getString("udpdown");
            String udpup = config.getServersArray().getJSONObject(pos1).getString("udpup");
            String v24 = config.getServersArray().getJSONObject(pos1).getString("v2rayJson");
        	String xxxnx = android.provider.Settings.Secure.getString(getContentResolver(),android.provider.Settings.Secure.ANDROID_ID);


			edit.putString(Settings.USUARIO_KEY,ssh_user );
			edit.putString(Settings.SENHA_KEY, ssh_password);
            edit.putString(Settings.SERVIDOR_KEY, ssh_server);
            edit.putString(Settings.PROXY_IP_KEY, remote_proxy);
            edit.putString(Settings.PROXY_PORTA_KEY, proxy_port);
            boolean sslType = config.getServersArray().getJSONObject(pos1).getBoolean("isSSL");
            boolean sslpayload = config.getServersArray().getJSONObject(pos1).getBoolean("isPayloadSSL");
            boolean inject = config.getServersArray().getJSONObject(pos1).getBoolean("isInject");
            boolean direct = config.getServersArray().getJSONObject(pos1).getBoolean("isDirect");
            boolean slow = config.getServersArray().getJSONObject(pos1).getBoolean("isSlow");
            boolean v2ray = config.getServersArray().getJSONObject(pos1).getBoolean("isV2ray");
            boolean isudp = config.getServersArray().getJSONObject(pos1).getBoolean("isudp");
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
			// UDP HYSTERIA
            if (isudp) {
                prefs.edit().putInt(Settings.TUNNELTYPE_KEY, Settings.bTUNNEL_TYPE_UDP).apply();
                prefs.edit().putString(Settings.UDP_BUFFER, udpbuffer).apply();
                prefs.edit().putString(Settings.UDP_SERVER, udpserver).apply();
                prefs.edit().putString(Settings.UDP_AUTH, udpauth).apply();
                prefs.edit().putString(Settings.UDP_OBFS, udpobfs).apply();
                prefs.edit().putString(Settings.UDP_DOWN, udpdown).apply();
                prefs.edit().putString(Settings.UDP_UP, udpup).apply();
            }
            
            
            if (v2ray) {
                prefs.edit().putInt(Settings.TUNNELTYPE_KEY, Settings.bTUNNEL_TYPE_V2RAY).apply();
                prefs.edit().putString(Settings.V2RAY_JSON, v24).apply();
            }

			edit.apply();

		} catch (Exception e) {
			SkStatus.logInfo(e.getMessage());
		}
	}
	 
    private BroadcastReceiver mActivityReceiver = new BroadcastReceiver() {
        @Override
        public void onReceive(Context context, Intent intent) {
            String action = intent.getAction();
            if (action == null)
                return;

            if (action.equals(UPDATE_VIEWS) && !isFinishing()) {
				setMainView();
			} else if (action.equals(UPDATE_TEXT)) {
				tutils.addTime((long) (2 * 3600 * 1000));
			}
			
        }
    };


	@Override
    public boolean onCreateOptionsMenu(Menu menu) {
        // Inflate the menu; this adds items to the action bar if it is present.
        getMenuInflater().inflate(R.menu.main_menu, menu);
        return true;
    }

	@Override
	public boolean onOptionsItemSelected(MenuItem item) {
		if (mDrawerPanel.getToogle() != null && mDrawerPanel.getToogle().onOptionsItemSelected(item)) {
            return true;
        }

		// Menu Itens
		switch (item.getItemId()) {
			
			case R.id.update:
				loading();
				updateConfig(false);
				break;
			
			case R.id.miSettings:
				Intent intentSettings = new Intent(this, ConfigGeralActivity.class);
				//intentSettings.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
				startActivity(intentSettings);
				break;

			case R.id.miExit:
				if (Build.VERSION.SDK_INT >= 16) {
					finishAffinity();
				}
				
				System.exit(0);
			break;
            
		}

		return super.onOptionsItemSelected(item);
	}

	@Override
	public void onDismiss(String payload) {
		
	}

	@Override
	public void onBackPressed() {
        showExitDialog();
	}
	
	private void checkNetwork() {
        ConnectivityManager connManager = (ConnectivityManager) getSystemService(Context.CONNECTIVITY_SERVICE);
        NetworkInfo mWifi = connManager.getNetworkInfo(ConnectivityManager.TYPE_WIFI);
        NetworkInfo mMobile = connManager.getNetworkInfo(ConnectivityManager.TYPE_MOBILE);

        if (mWifi.isConnected())
        {
	        toolbar_main.setSubtitle("WIFI: "+TunnelUtils.getLocalIpAddress());
			toolbar_main.setSubtitleTextAppearance(this, R.style.Toolbar_SubTitleText);

        } else if (mMobile.isConnected()) {
            
			toolbar_main.setSubtitle("DATOS: "+TunnelUtils.getLocalIpAddress());
			toolbar_main.setSubtitleTextAppearance(this, R.style.Toolbar_SubTitleText);
			
        } else {
			toolbar_main.setSubtitle("NO HAY CONEXION DE INTERNET");
			toolbar_main.setSubtitleTextAppearance(this, R.style.Toolbar_SubTitleText);
        }
	}
	
	private void updateHeaderCallback() {
		DataTransferStats dataTransferStats = StatisticGraphData.getStatisticData().getDataTransferStats();
		bytes_in.setText(dataTransferStats.byteCountToDisplaySize(dataTransferStats.getTotalBytesReceived(), false));
		bytes_out.setText(dataTransferStats.byteCountToDisplaySize(dataTransferStats.getTotalBytesSent(), false));
	}

	@Override
    public void onResume() {
        super.onResume();
		
		new Timer().schedule(new TimerTask()
			{
				@Override
				public void run()
				{
					runOnUiThread(new Runnable()
						{
							@Override
							public void run()
							{
								updateHeaderCallback();
								checkNetwork();
								//Network();
								// TODO: Implement this method
							}
						});
					// TODO: Implement this method
				}
			}, 0,1000);
		
		
		SkStatus.addStateListener(this);
		
		if (adsBannerView != null) {
			adsBannerView.resume();
		}
    }

	@Override
	protected void onPause() {
		super.onPause();
		
		SkStatus.removeStateListener(this);
		
		if (adsBannerView != null) {
			adsBannerView.pause();
		}
	}

	@Override
	protected void onDestroy() {
		super.onDestroy();

		LocalBroadcastManager.getInstance(this)
			.unregisterReceiver(mActivityReceiver);
			
		if (adsBannerView != null) {
			adsBannerView.destroy();
		}
	}


	/**
	 * DrawerLayout Listener
	 */

	/**
	 * Utils
	 */

	public static void updateMainViews(Context context) {
		Intent updateView = new Intent(UPDATE_VIEWS);
		LocalBroadcastManager.getInstance(context)
			.sendBroadcast(updateView);
	}
	
	public void showExitDialog() {
		AlertDialog dialog = new AlertDialog.Builder(this).
			create();
		dialog.setTitle(getString(R.string.attention));
		dialog.setMessage(getString(R.string.alert_exit));

		dialog.setButton(DialogInterface.BUTTON_POSITIVE, getString(R.
				string.exit),
			new DialogInterface.OnClickListener() {
				@Override
				public void onClick(DialogInterface dialog, int which)
				{
                    dialog.dismiss();
					Utils.exitAll(NetFreeMXMainActivity.this);
				}
			}
		);

		dialog.setButton(DialogInterface.BUTTON_NEGATIVE, getString(R.
				string.minimize),
			new DialogInterface.OnClickListener() {
				@Override
				public void onClick(DialogInterface dialog, int which) {
					// minimiza app
                    dialog.dismiss();
					Intent startMain = new Intent(Intent.ACTION_MAIN);
					startMain.addCategory(Intent.CATEGORY_HOME);
					startMain.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
					startActivity(startMain);
				}
			}
		);

		dialog.show();
	}

	public static void updatet(Context context) {
		Intent updateText = new Intent(UPDATE_TEXT);
		LocalBroadcastManager.getInstance(context)
				.sendBroadcast(updateText);
	}
    
    
    public void setMainView() {
        try {
            JSONObject object = config.getServersArray().getJSONObject(mainposition());
            String nombre = object.getString("Name");
            
			String pais = object.getString("sPais");
            servername.setText(nombre);
            
			if (pais.isEmpty() || pais == null) {
                serverpais.setText(getString(R.string.app_name));
            } else {
                serverpais.setText(pais);
            }
			
			
            setImagen(serverimage, object.getString("FLAG"));

        } catch(JSONException e) {

        } catch (Exception e) {

        }
    }

    public void setImagen(ImageView im, String nameo) throws Exception {
        InputStream inputStream = getAssets().open("flags/" + nameo + ".png");
		im.setImageDrawable(Drawable.createFromStream(inputStream, nameo + ".png"));
	}
    

}

