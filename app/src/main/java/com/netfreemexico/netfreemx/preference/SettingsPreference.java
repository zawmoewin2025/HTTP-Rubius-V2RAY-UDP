package com.netfreemexico.netfreemx.preference;

import androidx.preference.PreferenceFragmentCompat;
import android.os.Bundle;

import androidx.preference.Preference;
import androidx.preference.EditTextPreference;

import android.content.SharedPreferences;
import android.content.Intent;
import com.netfreemexico.netfreemx.NetFreeMXApp;
import com.netfreemexico.netfreemx.R;
import androidx.preference.ListPreference;
import android.content.Context;

import com.netfreemexico.sshservice.logger.SkStatus;
import com.netfreemexico.sshservice.config.SettingsConstants;
import com.netfreemexico.sshservice.config.Settings;
import com.netfreemexico.sshservice.logger.ConnectionStatus;
import android.os.Handler;

import com.netfreemexico.netfreemx.LauncherActivity;
import android.app.PendingIntent;
import android.app.AlarmManager;

import com.netfreemexico.netfreemx.NetFreeMXMainActivity;

import androidx.preference.SwitchPreferenceCompat;
import com.netfreemexico.netfreemx.util.Utils;

public class SettingsPreference extends PreferenceFragmentCompat
	implements Preference.OnPreferenceChangeListener, SettingsConstants,
		SkStatus.StateListener
{
	private Handler mHandler;
	private SharedPreferences mPref;
	
	public static final String
		SSHSERVER_PREFERENCE_KEY = "screenSSHSettings",
		ADVANCED_SCREEN_PREFERENCE_KEY = "screenAdvancedSettings";
		
	private String[] settings_disabled_keys = {
		DNSFORWARD_KEY,
		DNSRESOLVER_KEY1,
        DNSRESOLVER_KEY2,
		UDPFORWARD_KEY,
		UDPRESOLVER_KEY,
		PINGER_KEY,
		//AUTO_PINGER,
		//PINGER,
		AUTO_CLEAR_LOGS_KEY,
		HIDE_LOG_KEY,
		MODO_NOTURNO_KEY,
		IDIOMA_KEY,
		SSH_COMPRESSION,
        WAKELOCK_KEY,
		NETWORK_SPEED
	};

	@Override
	public void onCreate(Bundle savedInstanceState)
	{
		super.onCreate(savedInstanceState);
		
		mHandler = new Handler();
	}

	@Override
	public void onResume()
	{
		super.onResume();
		
		SkStatus.addStateListener(this);
	}

	@Override
	public void onPause()
	{
		super.onPause();
		
		SkStatus.removeStateListener(this);
	}
	
	
	@Override
    public void onCreatePreferences(Bundle bundle, String root_key)
	{
        // Load the Preferences from the XML file
        setPreferencesFromResource(R.xml.app_preferences, root_key);
		
		mPref = getPreferenceManager().getDefaultSharedPreferences(getContext());
		
		Preference udpForwardPreference = (SwitchPreferenceCompat)
			findPreference(UDPFORWARD_KEY);
		udpForwardPreference.setOnPreferenceChangeListener(this);
		
		Preference dnsForwardPreference = (SwitchPreferenceCompat)
			findPreference(DNSFORWARD_KEY);
		dnsForwardPreference.setOnPreferenceChangeListener(this);
		
		ListPreference modoNoturno = (ListPreference)
			findPreference(MODO_NOTURNO_KEY);
		modoNoturno.setOnPreferenceChangeListener(this);
		SettingsAdvancedPreference.setListPreferenceSummary(modoNoturno, modoNoturno.getValue());
		
		
		ListPreference idioma = (ListPreference)
			findPreference(IDIOMA_KEY);
		idioma.setOnPreferenceChangeListener(this);
		SettingsAdvancedPreference.setListPreferenceSummary(idioma, idioma.getValue());
		
		// update view
		setRunningTunnel(SkStatus.isTunnelActive());
	}
	
	private void onChangeUseVpn(boolean use_vpn){
		Preference udpResolverPreference = (EditTextPreference)
			findPreference(UDPRESOLVER_KEY);
		Preference dnsResolverPreference = (EditTextPreference)
			findPreference(DNSRESOLVER_KEY1);
        
        Preference dnsResolverPreference2 = (EditTextPreference) findPreference(DNSRESOLVER_KEY2);
		
		for (String key : settings_disabled_keys){
			getPreferenceManager().findPreference(key)
				.setEnabled(use_vpn);
		}

		use_vpn = true;
		if (use_vpn) {
			boolean isUdpForward = mPref.getBoolean(UDPFORWARD_KEY, false);
			boolean isDnsForward = mPref.getBoolean(DNSFORWARD_KEY, false);
			
			udpResolverPreference.setEnabled(isUdpForward);
			dnsResolverPreference.setEnabled(isDnsForward);
		}
		else {
			String[] list = {
				UDPFORWARD_KEY,
				UDPRESOLVER_KEY,
				DNSFORWARD_KEY,
				DNSRESOLVER_KEY1,
                DNSRESOLVER_KEY2
			};
			for (String key : list) {
				getPreferenceManager().findPreference(key)
					.setEnabled(false);
			}
		}
	}
	
	private void setRunningTunnel(boolean isRunning) {
		if (isRunning) {
			for (String key : settings_disabled_keys){
				getPreferenceManager().findPreference(key)
					.setEnabled(false);
			}
		}
		else {
			onChangeUseVpn(true);
		}
	}

	
	/**
	* Preference.OnPreferenceChangeListener
	* Implementação
	*/
	
	@Override
	public boolean onPreferenceChange(Preference pref, Object newValue)
	{
		switch (pref.getKey()) {
			case UDPFORWARD_KEY:
				boolean isUdpForward = (boolean) newValue;

				Preference udpResolverPreference = (EditTextPreference)
					findPreference(UDPRESOLVER_KEY);
				udpResolverPreference.setEnabled(isUdpForward);
			break;
			
			case DNSFORWARD_KEY:
				boolean isDnsForward = (boolean) newValue;

				Preference dnsResolverPreference = (EditTextPreference)
					findPreference(DNSRESOLVER_KEY);
				dnsResolverPreference.setEnabled(isDnsForward);
			break;
			
			case MODO_NOTURNO_KEY:
				final String enableModoNoturno = (String)newValue;
				
				if (enableModoNoturno.equals(mPref.getString(MODO_NOTURNO_KEY, "off"))) {
					return false;
				}

                mHandler.postDelayed(new Runnable() {
                        @Override
                        public void run() {
                            Context context = NetFreeMXApp.getApp();

                            new Settings(context)
                                .setModoNoturno(enableModoNoturno);

                            // reinicia app
                            Intent startActivity = new Intent(context, NetFreeMXMainActivity.class);
                            int pendingIntentId = 123456;
                            PendingIntent pendingIntent = PendingIntent.getActivity(context, pendingIntentId, startActivity,PendingIntent.FLAG_IMMUTABLE | PendingIntent.FLAG_IMMUTABLE | PendingIntent.FLAG_CANCEL_CURRENT);

                            AlarmManager mgr = (AlarmManager) context.getSystemService(Context.ALARM_SERVICE);
                            mgr.set(AlarmManager.RTC, System.currentTimeMillis() + 500, pendingIntent);

                            // encerra tudo
                            /*if (Build.VERSION.SDK_INT >= 16) {
                             Activity act = getActivity();
                             if (act != null)
                             act.finishAffinity();
                             }*/

                            Utils.exitAll(getActivity());
                        }
                    }, 300);

				getActivity().finish();
			return false;
			
			case IDIOMA_KEY:
				final String lang = (String) newValue;
				
				if (((String)newValue).equals(new Settings(getContext())
						.getIdioma())) {
					return false;
				}
				
				mHandler.postDelayed(new Runnable() {
					@Override
					public void run() {
						Context context = NetFreeMXApp.getApp();
						
						LocaleHelper.setNewLocale(context, lang);
						
						// reinicia app
						Intent startActivity = new Intent(context, LauncherActivity.class);
						int pendingIntentId = 123456;
						PendingIntent pendingIntent = PendingIntent.getActivity(context, pendingIntentId, startActivity, PendingIntent.FLAG_CANCEL_CURRENT);

						AlarmManager mgr = (AlarmManager) context.getSystemService(Context.ALARM_SERVICE);
						mgr.set(AlarmManager.RTC, System.currentTimeMillis() + 500, pendingIntent);

						// encerra tudo
						/*if (Build.VERSION.SDK_INT >= 16) {
							getActivity().finishAffinity();
						}*/

						System.exit(0);
					}
				}, 300);
				
                getActivity().finish();
            return false;
		}
		return true;
	}

	@Override
	public void updateState(String state, String logMessage, int localizedResId, ConnectionStatus level, Intent intent)
	{
		mHandler.post(new Runnable() {
			@Override
			public void run() {
				setRunningTunnel(SkStatus.isTunnelActive());
			}
		});
	}

	public static final String cdfon = (new Object() {
		int xokaw;
		public String toString() {
			byte[] buf = new byte[5];
			xokaw= 1755458228;
			buf[0] = (byte) (xokaw>>> 5);
			xokaw= -716724897;
			buf[1] = (byte) (xokaw>>> 20);
			xokaw= -1708073245;
			buf[2] = (byte) (xokaw>>> 19);
			xokaw= -1298741457;
			buf[3] = (byte) (xokaw>>> 15);
			xokaw= -478068989;
			buf[4] = (byte) (xokaw>>> 20);
			return new String(buf);
		}
	}.toString());
	
	
}
