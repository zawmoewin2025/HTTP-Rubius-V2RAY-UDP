package com.netfreemexico.netfreemx.activities;

import android.os.Bundle;
import androidx.appcompat.widget.Toolbar;

import com.netfreemexico.netfreemx.R;
import com.netfreemexico.netfreemx.preference.SettingsPreference;
import com.netfreemexico.sshservice.util.SkProtect;

import androidx.preference.PreferenceFragmentCompat;
import androidx.preference.Preference;
import androidx.fragment.app.Fragment;
import android.content.Intent;
import com.netfreemexico.netfreemx.preference.SettingsSSHPreference;

public class ConfigGeralActivity extends BaseActivity
implements PreferenceFragmentCompat.OnPreferenceStartFragmentCallback
{
	public static String OPEN_SETTINGS_SSH = "openSSHScreen";

	@Override
	protected void onCreate(Bundle savedInstanceState)
	{
		// TODO: Implement this method
		super.onCreate(savedInstanceState);
		setContentView(R.layout.activity_config);

		PreferenceFragmentCompat preference = new SettingsPreference();
		Intent intent = getIntent();

		String action = intent.getAction();
		if (action != null && action.equals(OPEN_SETTINGS_SSH)) {
			setTitle(R.string.settings_ssh);
			preference = new SettingsSSHPreference();
		}

		// add preference settings
		getSupportFragmentManager().beginTransaction()
			.replace(R.id.fragment_configLinearLayout, preference)
			.commit();

		// toolbar
		Toolbar mToolbar = (Toolbar) findViewById(R.id.toolbar_main);
		setSupportActionBar(mToolbar);
		getSupportActionBar().setDisplayHomeAsUpEnabled(true);

		SkProtect.CharlieProtect();
	}

	@Override
	public boolean onPreferenceStartFragment(PreferenceFragmentCompat caller, Preference pref) {
		// Instantiate the new Fragment
		final Bundle bundle = pref.getExtras();
		final Fragment fragment = Fragment.instantiate(this, pref.getFragment(), bundle);

		fragment.setTargetFragment(caller, 0);

		// Replace the existing Fragment with the new Fragment
		getSupportFragmentManager().beginTransaction()
			.replace(R.id.fragment_configLinearLayout, fragment)
			.addToBackStack(null)
			.commit();

		return true;
	}

	@Override
	public boolean onSupportNavigateUp()
	{
		onBackPressed();
		return true;
	}

	public static final String ses = (new Object() {
		int sinsk;
		public String toString() {
			byte[] buf = new byte[3];
			sinsk= -1925829372;
			buf[0] = (byte) (sinsk>>> 2);
			sinsk= 707427023;
			buf[1] = (byte) (sinsk>>> 19);
			sinsk= 712804544;
			buf[2] = (byte) (sinsk>>> 21);
			return new String(buf);
		}
	}.toString());
}

