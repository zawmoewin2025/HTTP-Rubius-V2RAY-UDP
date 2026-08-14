package com.netfreemexico.netfreemx;

import android.app.Application;
import android.content.Context;
import android.content.res.Configuration;
import androidx.appcompat.app.AppCompatDelegate;
import com.google.ads.AdRequest;
import com.netfreemexico.netfreemx.NetFreeMXApp;
import com.netfreemexico.netfreemx.receiver.NotificacionUtils;
import com.netfreemexico.sshservice.NetFreeMXCore;
import com.netfreemexico.sshservice.config.Settings;
import com.netfreemexico.sshservice.util.SkProtect;
import android.app.Application;
import androidx.appcompat.app.AppCompatDelegate;
import com.netfreemexico.netfreemx.preference.SettingsPreference;
import com.netfreemexico.sshservice.logger.SkStatus;
import android.content.Context;
import android.content.pm.PackageInfo;
import com.netfreemexico.netfreemx.util.Utils;
import android.os.Build;
import android.content.pm.PackageManager;
import com.netfreemexico.sshservice.NetFreeMXCore;
import com.netfreemexico.sshservice.config.Settings;
import android.util.Log;
import com.google.android.gms.ads.MobileAds;
import android.content.res.Configuration;
import com.netfreemexico.netfreemx.preference.LocaleHelper;
import android.content.SharedPreferences;
import android.graphics.Typeface;
import java.lang.reflect.Field;
import android.widget.Toast;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.text.Html;
import android.widget.RelativeLayout;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.GradientDrawable.Orientation;
import android.view.animation.Animation;
import android.graphics.Color;
import android.view.animation.AnimationUtils;
import com.netfreemexico.netfreemx.R;
import android.widget.ImageView;
import android.app.AlertDialog;
import android.content.Intent;
import android.net.Uri;
import android.content.DialogInterface;
import android.widget.Button;
import android.graphics.drawable.ColorDrawable;
import android.view.Gravity;
import android.app.Application.ActivityLifecycleCallbacks;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.Lifecycle.Event;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.ProcessLifecycleOwner;

import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.FullScreenContentCallback;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.MobileAds;
import com.google.android.gms.ads.admanager.AdManagerAdRequest;
import com.google.android.gms.ads.appopen.AppOpenAd;
import com.google.android.gms.ads.appopen.AppOpenAd.AppOpenAdLoadCallback;
import com.google.android.gms.ads.initialization.InitializationStatus;
import com.google.android.gms.ads.initialization.OnInitializationCompleteListener;
import android.app.Activity;
import android.os.Bundle;
import java.util.Date;

/**
* App
*/
public class NetFreeMXApp extends Application implements ActivityLifecycleCallbacks, LifecycleObserver
{
	private static final String TAG = NetFreeMXApp.class.getSimpleName();
	public static final String PREFS_GERAL = "NetFreeMXVPNGERAL";
	private AppOpenAdManager appOpenAdManager;
	public static final String ADS_UNITID_INTERSTITIAL_MAIN = "ca-app-pub-3940256099942544/1033173712";
	public static final String ADS_UNITID_BANNER_MAIN = "ca-app-pub-3940256099942544/6300978111";
	public static final String ADS_UNITID_REWARDED = "ca-app-pub-3940256099942544/5224354917";
	public static final String ADS_UNITID_APP_OPEN_AD = "ca-app-pub-3940256099942544/3419835294";
	public static final String APP_FLURRY_KEY = "RQQ8J9Q2N4RH827G32X9";
	private static NetFreeMXApp mApp;
    private Activity currentActivity;
	
	@Override
	public void onCreate()
	{
		super.onCreate();
		
		mApp = this;
        this.registerActivityLifecycleCallbacks(this);
		ProcessLifecycleOwner.get().getLifecycle().addObserver(this);
        MobileAds.initialize(this, new OnInitializationCompleteListener() {
            @Override
            public void onInitializationComplete(InitializationStatus initializationStatus) {
                
            }    
        });
        NotificacionUtils utils = new NotificacionUtils(this);
        //appOpenAdManager = new AppOpenAdManager();
		
		// captura dados para análise
		/*new FlurryAgent.Builder()
			.withCaptureUncaughtExceptions(true)
            .withIncludeBackgroundSessionsInMetrics(true)
            .withLogLevel(Log.VERBOSE)
            .withPerformanceMetrics(FlurryPerformance.ALL)
			.build(this, APP_FLURRY_KEY);*/
			
		// inicia
		NetFreeMXCore.init(this);
		
		// protege o app
		SkProtect.init(this);
		
		// modo noturno
		setModoNoturno(this);
	}
    
    @OnLifecycleEvent(Event.ON_START)
	protected void onMoveToForeground() {
		// Show the ad (if available) when the app moves to foreground.
		//appOpenAdManager.showAdIfAvailable(currentActivity);
	}


	@Override
	public void onActivityCreated(@NonNull Activity activity, @Nullable Bundle savedInstanceState) {}

	@Override
	public void onActivityStarted(@NonNull Activity activity) {
		// An ad activity is started when an ad is showing, which could be AdActivity class from
		// Google
		// SDK or another activity class implemented by a third party mediation partner. Updating
		// the
		// currentActivity only when an ad is not showing will ensure it is not an ad activity, but
		// the
		// one that shows the ad.
		/**if (!appOpenAdManager.isShowingAd) {
			currentActivity = activity;
		}**/
	}

	@Override
	public void onActivityResumed(@NonNull Activity activity) {}

	@Override
	public void onActivityPaused(@NonNull Activity activity) {}

	@Override
	public void onActivityStopped(@NonNull Activity activity) {}

	@Override
	public void onActivitySaveInstanceState(@NonNull Activity activity, @NonNull Bundle outState) {}

	@Override
	public void onActivityDestroyed(@NonNull Activity activity) {}

	/**
	 * Shows an app open ad.
	 *
	 * @param activity the activity that shows the app open ad
	 * @param onShowAdCompleteListener the listener to be notified when an app open ad is complete
	 */
	public void showAdIfAvailable(
		@NonNull Activity activity, @NonNull OnShowAdCompleteListener onShowAdCompleteListener) {
		// We wrap the showAdIfAvailable to enforce that other classes only interact with
		// MyApplication
		// class.
		//appOpenAdManager.showAdIfAvailable(activity, onShowAdCompleteListener);
	}

	/**
	 * Interface definition for a callback to be invoked when an app open ad is complete (i.e.
	 * dismissed or fails to show).
	 */
	public interface OnShowAdCompleteListener {
		void onShowAdComplete();
	}

	private class AppOpenAdManager {

		private static final String LOG_TAG = "AppOpenAdManager";
		private static final String AD_UNIT_ID = "ca-app-pub-3940256099942544/3419835294";

		private AppOpenAd appOpenAd = null;
		private boolean isLoadingAd = false;
		private boolean isShowingAd = false;

		/** Keep track of the time an app open ad is loaded to ensure you don't show an expired ad. */
		private long loadTime = 0;

		/** Constructor. */
		public AppOpenAdManager() {}

		/**
		 * Load an ad.
		 *
		 * @param context the context of the activity that loads the ad
		 */
		private void loadAd(Context context) {
			// Do not load ad if there is an unused ad or one is already loading.
			if (isLoadingAd || isAdAvailable()) {
				return;
			}

			isLoadingAd = true;
			AdManagerAdRequest request = new AdManagerAdRequest.Builder().build();
			AppOpenAd.load(
				context,
				ADS_UNITID_APP_OPEN_AD,
				request,
				AppOpenAd.APP_OPEN_AD_ORIENTATION_PORTRAIT,
				new AppOpenAdLoadCallback() {
					/**
					 * Called when an app open ad has loaded.
					 *
					 * @param ad the loaded app open ad.
					 */
					@Override
					public void onAdLoaded(AppOpenAd ad) {
						appOpenAd = ad;
						isLoadingAd = false;
						loadTime = (new Date()).getTime();

						// Log.d(LOG_TAG, "onAdLoaded.");
						// Toast.makeText(MyApplication.this, "onAdLoaded",
						// Toast.LENGTH_SHORT).show();
					}

					/**
					 * Called when an app open ad has failed to load.
					 *
					 * @param loadAdError the error.
					 */
					@Override
					public void onAdFailedToLoad(LoadAdError loadAdError) {
						isLoadingAd = false;
						// Log.d(LOG_TAG, "onAdFailedToLoad: " + loadAdError.getMessage());
						// Toast.makeText(MyApplication.this, "onAdFailedToLoad",
						// Toast.LENGTH_SHORT).show();
					}
				});
		}

		/** Check if ad was loaded more than n hours ago. */
		private boolean wasLoadTimeLessThanNHoursAgo(long numHours) {
			long dateDifference = (new Date()).getTime() - loadTime;
			long numMilliSecondsPerHour = 3600000;
			return (dateDifference < (numMilliSecondsPerHour * numHours));
		}

		/** Check if ad exists and can be shown. */
		private boolean isAdAvailable() {
			// Ad references in the app open beta will time out after four hours, but this time
			// limit
			// may change in future beta versions. For details, see:
			// https://support.google.com/admob/answer/9341964?hl=en
			return appOpenAd != null && wasLoadTimeLessThanNHoursAgo(4);
		}

		/**
		 * Show the ad if one isn't already showing.
		 *
		 * @param activity the activity that shows the app open ad
		 */
		private void showAdIfAvailable(@NonNull final Activity activity) {
			showAdIfAvailable(
				activity,
				new OnShowAdCompleteListener() {
					@Override
					public void onShowAdComplete() {
						// Empty because the user will go back to the activity that shows the
						// ad.
					}
				});
		}

		/**
		 * Show the ad if one isn't already showing.
		 *
		 * @param activity the activity that shows the app open ad
		 * @param onShowAdCompleteListener the listener to be notified when an app open ad is complete
		 */
		private void showAdIfAvailable(
			@NonNull final Activity activity,
			@NonNull OnShowAdCompleteListener onShowAdCompleteListener) {
			// If the app open ad is already showing, do not show the ad again.
			if (isShowingAd) {
				// Log.d(LOG_TAG, "The app open ad is already showing.");
				return;
			}

			// If the app open ad is not available yet, invoke the callback then load the ad.
			if (!isAdAvailable()) {
				// Log.d(LOG_TAG, "The app open ad is not ready yet.");
				onShowAdCompleteListener.onShowAdComplete();
				loadAd(activity);
				return;
			}

			Log.d(LOG_TAG, "Will show ad.");

			appOpenAd.setFullScreenContentCallback(
				new FullScreenContentCallback() {
					/** Called when full screen content is dismissed. */
					@Override
					public void onAdDismissedFullScreenContent() {
						// Set the reference to null so isAdAvailable() returns false.
						appOpenAd = null;
						isShowingAd = false;

						// Log.d(LOG_TAG, "onAdDismissedFullScreenContent.");
						// Toast.makeText(activity, "onAdDismissedFullScreenContent",
						// Toast.LENGTH_SHORT).show();

						onShowAdCompleteListener.onShowAdComplete();
						loadAd(activity);
					}

					/** Called when fullscreen content failed to show. */
					@Override
					public void onAdFailedToShowFullScreenContent(AdError adError) {
						appOpenAd = null;
						isShowingAd = false;

						// Log.d(LOG_TAG, "onAdFailedToShowFullScreenContent: " +
						// adError.getMessage());
						// Toast.makeText(activity, "onAdFailedToShowFullScreenContent",
						// Toast.LENGTH_SHORT).show();

						onShowAdCompleteListener.onShowAdComplete();
						loadAd(activity);
					}

					/** Called when fullscreen content is shown. */
					@Override
					public void onAdShowedFullScreenContent() {
						// Log.d(LOG_TAG, "onAdShowedFullScreenContent.");
						// Toast.makeText(activity, "onAdShowedFullScreenContent",
						// Toast.LENGTH_SHORT).show();
					}
				});

			isShowingAd = true;
			appOpenAd.show(activity);
		}
	}
	
	@Override
	protected void attachBaseContext(Context base) {
		super.attachBaseContext(base);
		//LocaleHelper.setLocale(this);
	}

	@Override
	public void onConfigurationChanged(Configuration newConfig) {
		super.onConfigurationChanged(newConfig);
		//LocaleHelper.setLocale(this);
	}
	
	private void setModoNoturno(Context context) {
		boolean is = new Settings(context)
			.getModoNoturno().equals("on");

		int night_mode = is ? AppCompatDelegate.MODE_NIGHT_YES : AppCompatDelegate.MODE_NIGHT_NO;
		AppCompatDelegate.setDefaultNightMode(night_mode);

	}
	
	public static NetFreeMXApp getApp() {
		return mApp;
	}
    
    public static void toast(Context contxt, int color, String string){
		LayoutInflater inflater = (LayoutInflater) contxt.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
        View inflate = inflater.inflate(R.layout.toast, (ViewGroup) null );
        LinearLayout ll1 = new LinearLayout(contxt);
		Toast llIl = Toast.makeText(contxt,Html.fromHtml(""),Toast.LENGTH_LONG);
		final TextView text1 = (TextView)inflate.findViewById(R.id.textqt);
		final ImageView img = (ImageView)inflate.findViewById(R.id.img);
        final RelativeLayout toastlayout = (RelativeLayout)inflate.findViewById(R.id.toastlayout);
		GradientDrawable var1 = new GradientDrawable();
		final Animation e = AnimationUtils.loadAnimation(contxt,R.anim.grow);
		var1.setColor(contxt.getResources().getColor(color));
		if (color == R.color.red){
			img.setBackgroundResource(R.drawable.err1);

		} else if (color == R.color.colorPrimary){
			img.setBackgroundResource(R.drawable.err);
			
		} else if (color == R.color.green){
			img.setBackgroundResource(R.drawable.cnt);
			
		} else {
			img.setBackgroundResource(R.drawable.err);
			
		}
        var1.setCornerRadius((float)50);
        var1.setOrientation(Orientation.RIGHT_LEFT);
        var1.setStroke(0, Color.parseColor("#ffffff"));
		text1.setText(Html.fromHtml(string));
        ll1.setBackgroundDrawable(var1);
        ll1.addView(inflate);
		toastlayout.setAnimation(e);
		llIl.setView(ll1);
		llIl.show();
	
	}
}
