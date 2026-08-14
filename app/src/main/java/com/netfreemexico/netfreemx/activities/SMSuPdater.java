package com.netfreemexico.netfreemx.activities;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.preference.PreferenceManager;
import com.netfreemexico.netfreemx.R;
import com.netfreemexico.netfreemx.NetFreeMXMainActivity;
import com.netfreemexico.netfreemx.util.Utils;
import org.json.JSONObject;

public class SMSuPdater
{
	private SharedPreferences pref;



	public SMSuPdater(final NetFreeMXMainActivity h){
		pref = PreferenceManager.getDefaultSharedPreferences(h);
		new SMS_Updater(h, new SMS_Updater.Listener() {
				@Override
				public void onCompleted(final String SMS)
				{

					try
					{
						JSONObject sms_js = new JSONObject(SMS);
						if (sms_js.getInt("SendMessage") == pref.getInt(Utils.CurrentSMSVersion, 0))
						{
						}
						else
						{
							pref.edit().putBoolean("firstStartSMS", true).commit();
							if (new Boolean(pref.getBoolean("firstStartSMS", true)).booleanValue())
							{
								StringBuffer sb = new StringBuffer();
								sb.append(sms_js.getString("MyMessage"));

								NotificationManager notificationManager = (NotificationManager) h.getSystemService(Context.NOTIFICATION_SERVICE); 
								Notification.Builder notification = new Notification.Builder(h);
								if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
									notification.setChannelId(h.getPackageName() + ".smsupdater");
									createNotificationChannel(notificationManager, h.getPackageName() + ".smsupdater");
								}
								notification.setStyle(new Notification.BigTextStyle(notification)
								    .bigText(sb.toString())
								    .setBigContentTitle("New Message From Admin")
								    .setSummaryText("Announcements"))
									.setContentTitle("New Message From Admin")
									.setContentText(sb.toString())
									.setDefaults(Notification.DEFAULT_ALL)
									.setPriority(Notification.PRIORITY_HIGH)
									.setSmallIcon(R.drawable.ic_launcher);
								notificationManager.notify(4129,notification.getNotification());
								


							}
						}
					}
					catch (Exception e)
					{
					}
				}



				@Override
				public void onCancelled()
				{

				}

				@Override
				public void onException(String ex)
				{

				}
			}).execute();
	}
	
	private void createNotificationChannel(NotificationManager notificationManager, String id)
	{
		NotificationChannel mChannel = new NotificationChannel(id, "SMSuUpdater Notification", NotificationManager.IMPORTANCE_HIGH);
		mChannel.setShowBadge(true);
		notificationManager.createNotificationChannel(mChannel);
		// TODO: Implement this method
	}
}

