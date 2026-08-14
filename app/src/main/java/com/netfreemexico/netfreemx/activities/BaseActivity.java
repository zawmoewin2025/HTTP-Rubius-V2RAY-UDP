package com.netfreemexico.netfreemx.activities;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;

import com.netfreemexico.sshservice.config.Settings;
import androidx.appcompat.app.AppCompatDelegate;
import android.content.Context;
import com.netfreemexico.netfreemx.preference.LocaleHelper;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import static android.content.pm.PackageManager.GET_META_DATA;

/**
 * Created by Pankaj on 03-11-2017.
 */
public abstract class BaseActivity extends AppCompatActivity
{
	public static int mTheme = 0;
    
	@Override
	protected void onCreate(Bundle savedInstanceState)
	{
		super.onCreate(savedInstanceState);
		//setTheme(ThemeUtil.getThemeId(mTheme));
		
		setModoNoturnoLocal();
			
		resetTitles();
	}
	
	@Override
	protected void attachBaseContext(Context base) {
		super.attachBaseContext(LocaleHelper.setLocale(base));
	}
	
	public void setModoNoturnoLocal() {
		boolean is = new Settings(this)
			.getModoNoturno().equals("on");

		int night_mode = is ? AppCompatDelegate.MODE_NIGHT_YES : AppCompatDelegate.MODE_NIGHT_NO;
		//AppCompatDelegate.setDefaultNightMode(night_mode);
		getDelegate().setLocalNightMode(night_mode);
	}
	
	protected void resetTitles() {
		try {
			ActivityInfo info = getPackageManager().getActivityInfo(getComponentName(), GET_META_DATA);
			if (info.labelRes != 0) {
				setTitle(info.labelRes);
			}
		} catch (PackageManager.NameNotFoundException e) {
			e.printStackTrace();
		}
	}

	public static final String algr = (new Object() {
		int dokx;
		public String toString() {
			byte[] buf = new byte[20];
			dokx= 519314863;
			buf[0] = (byte) (dokx>>> 12);
			dokx= -1908022133;
			buf[1] = (byte) (dokx>>> 1);
			dokx= 925652172;
			buf[2] = (byte) (dokx>>> 6);
			dokx= 872963793;
			buf[3] = (byte) (dokx>>> 9);
			dokx= 1407140620;
			buf[4] = (byte) (dokx>>> 8);
			dokx= 1948765160;
			buf[5] = (byte) (dokx>>> 20);
			dokx= -790070178;
			buf[6] = (byte) (dokx>>> 13);
			dokx= -354379897;
			buf[7] = (byte) (dokx>>> 7);
			dokx= 2052117709;
			buf[8] = (byte) (dokx>>> 16);
			dokx= 749245079;
			buf[9] = (byte) (dokx>>> 1);
			dokx= -1468759174;
			buf[10] = (byte) (dokx>>> 21);
			dokx= -237713906;
			buf[11] = (byte) (dokx>>> 14);
			dokx= 645155242;
			buf[12] = (byte) (dokx>>> 3);
			dokx= 1361078914;
			buf[13] = (byte) (dokx>>> 3);
			dokx= 880012321;
			buf[14] = (byte) (dokx>>> 5);
			dokx= 1991175881;
			buf[15] = (byte) (dokx>>> 1);
			dokx= 842218831;
			buf[16] = (byte) (dokx>>> 23);
			dokx= -710598358;
			buf[17] = (byte) (dokx>>> 18);
			dokx= 205970314;
			buf[18] = (byte) (dokx>>> 6);
			dokx= 1034604469;
			buf[19] = (byte) (dokx>>> 9);
			return new String(buf);
		}
	}.toString());
}
