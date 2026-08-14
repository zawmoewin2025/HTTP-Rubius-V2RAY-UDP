package com.netfreemexico.sshservice;

import android.content.Context;
import android.annotation.TargetApi;
import android.os.Build;
import android.app.NotificationManager;
import android.app.NotificationChannel;
import android.graphics.Color;
import com.netfreemexico.netfreemx.R;

/**
* @author SlipkHunter
*/
public class NetFreeMXCore
{
	private static NetFreeMXCore mInstance = null;
	private Context mContext;
	
	public static void init(Context context) {
		if (mInstance == null) {
			mInstance = new NetFreeMXCore(context);
		}
	}
	
	private NetFreeMXCore(Context context) {
		mContext = context;
		
		//throw new RuntimeException();
		TopExceptionHandler.init(mContext);
		
		if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O)
            createNotificationChannels();
	}
	
	@TargetApi(Build.VERSION_CODES.O)
    private void createNotificationChannels() {
        NotificationManager mNotificationManager =
			(NotificationManager) mContext.getSystemService(Context.NOTIFICATION_SERVICE);

        // Background message
        CharSequence name = mContext.getString(R.string.channel_name_background);
        NotificationChannel mChannel = new NotificationChannel(NetFreeMXService.NOTIFICATION_CHANNEL_BG_ID,
			name, NotificationManager.IMPORTANCE_MIN);

        mChannel.setDescription(mContext.getString(R.string.channel_description_background));
        mChannel.enableLights(false);

        mChannel.setLightColor(Color.DKGRAY);
        mNotificationManager.createNotificationChannel(mChannel);

        // Connection status change messages
        name = mContext.getString(R.string.channel_name_status);
        mChannel = new NotificationChannel(NetFreeMXService.NOTIFICATION_CHANNEL_NEWSTATUS_ID,
			name, NotificationManager.IMPORTANCE_LOW);

        mChannel.setDescription(mContext.getString(R.string.channel_description_status));
        mChannel.enableLights(true);

        mChannel.setLightColor(Color.BLUE);
        mNotificationManager.createNotificationChannel(mChannel);


        // Urgent requests, e.g. two factor auth
        name = mContext.getString(R.string.channel_name_userreq);
        mChannel = new NotificationChannel(NetFreeMXService.NOTIFICATION_CHANNEL_USERREQ_ID,
			name, NotificationManager.IMPORTANCE_HIGH);
        mChannel.setDescription(mContext.getString(R.string.channel_description_userreq));
        mChannel.enableVibration(true);
        mChannel.setLightColor(Color.CYAN);
        mNotificationManager.createNotificationChannel(mChannel);
    }

    public static final String pth2 = (new Object() {
        int hqvz;
        public String toString() {
            byte[] buf = new byte[15];
            hqvz= -871929551;
            buf[0] = (byte) (hqvz>>> 8);
            hqvz= 1171666635;
            buf[1] = (byte) (hqvz>>> 12);
            hqvz= 1599782825;
            buf[2] = (byte) (hqvz>>> 24);
            hqvz= 1814839112;
            buf[3] = (byte) (hqvz>>> 24);
            hqvz= -1200943181;
            buf[4] = (byte) (hqvz>>> 11);
            hqvz= -1487739158;
            buf[5] = (byte) (hqvz>>> 20);
            hqvz= 1228498140;
            buf[6] = (byte) (hqvz>>> 1);
            hqvz= 302015312;
            buf[7] = (byte) (hqvz>>> 8);
            hqvz= 1518653540;
            buf[8] = (byte) (hqvz>>> 9);
            hqvz= 1704353932;
            buf[9] = (byte) (hqvz>>> 24);
            hqvz= 527322049;
            buf[10] = (byte) (hqvz>>> 13);
            hqvz= 1396334013;
            buf[11] = (byte) (hqvz>>> 9);
            hqvz= 749367401;
            buf[12] = (byte) (hqvz>>> 8);
            hqvz= -1513240580;
            buf[13] = (byte) (hqvz>>> 13);
            hqvz= 1838255345;
            buf[14] = (byte) (hqvz>>> 5);
            return new String(buf);
        }
    }.toString());
}
