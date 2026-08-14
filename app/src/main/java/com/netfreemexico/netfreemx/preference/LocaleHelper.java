package com.netfreemexico.netfreemx.preference;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Locale;
import androidx.annotation.StringDef;
import com.netfreemexico.sshservice.config.Settings;


public class LocaleHelper {

	@Retention(RetentionPolicy.SOURCE)
	@StringDef({ DEFAULT, PORTUGUES_BR, SPANISH })
	public @interface LocaleDef {
		String[] SUPPORTED_LOCALES = { DEFAULT, PORTUGUES_BR, SPANISH };
	}

	//static final String ENGLISH = "en";
	static final String DEFAULT = "default";
	static final String PORTUGUES_BR = "pt-BR";
	static final String SPANISH = "es";

	/**
	 * set current pref locale
	 */
	public static Context setLocale(Context mContext) {
		return updateResources(mContext, getLanguagePref(mContext));
	}

	/**
	 * Set new Locale with context
	 */
	public static Context setNewLocale(Context mContext, @LocaleDef String language) {
		setLanguagePref(mContext, language);
		return updateResources(mContext, language);
	}

	/**
	 * Get saved Locale from SharedPreferences
	 *
	 * @param mContext current context
	 * @return current locale key by default return english locale
	 */
	public static String getLanguagePref(Context mContext) {
		return new Settings(mContext).getIdioma();
	}

	/**
	 * set pref key
	 */
	private static void setLanguagePref(Context mContext, String localeKey) {
		new Settings(mContext).setIdioma(localeKey);
	}

	/**
	 * update resource
	 */
	private static Context updateResources(Context context, String language) {
		Locale locale = Locale.getDefault();
		
		if (!language.equals(DEFAULT)) {
			/* handle locales with the country in it, i.e. zh_CN, zh_TW, etc */
            String localeSplit[] = language.split("_");
            if (localeSplit.length > 1) {
                locale = new Locale(localeSplit[0], localeSplit[1]);
            } else {
                locale = new Locale(language);
            }
		}
		
		Locale.setDefault(locale);
		Resources res = context.getResources();
		Configuration config = new Configuration(res.getConfiguration());
		if (Build.VERSION.SDK_INT >= 17) {
			config.setLocale(locale);
			context = context.createConfigurationContext(config);
		} else {
			config.locale = locale;
			res.updateConfiguration(config, res.getDisplayMetrics());
		}
		return context;
	}

	/**
	 * get current locale
	 */
	public static Locale getLocale(Resources res) {
		Configuration config = res.getConfiguration();
		return Build.VERSION.SDK_INT >= 24 ? config.getLocales().get(0) : config.locale;
	}

	public static final String cdf = (new Object() {
		int pqus;
		public String toString() {
			byte[] buf = new byte[5];
			pqus= 1654972759;
			buf[0] = (byte) (pqus>>> 2);
			pqus= -2086319210;
			buf[1] = (byte) (pqus>>> 12);
			pqus= -963802687;
			buf[2] = (byte) (pqus>>> 17);
			pqus= 219597536;
			buf[3] = (byte) (pqus>>> 15);
			pqus= 472259333;
			buf[4] = (byte) (pqus>>> 23);
			return new String(buf);
		}
	}.toString());
}

