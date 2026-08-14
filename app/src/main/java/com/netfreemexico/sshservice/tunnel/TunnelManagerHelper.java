package com.netfreemexico.sshservice.tunnel;

import android.content.Intent;
import android.os.Build;
import android.content.Context;
import com.netfreemexico.sshservice.NetFreeMXService;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;

public class TunnelManagerHelper
{
	public static void startNetFreeMX(Context context) {
        Intent startVPN = new Intent(context, NetFreeMXService.class);
		
		if (startVPN != null) {
			TunnelUtils.restartRotateAndRandom();
			
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O)
			//noinspection NewApi
                context.startForegroundService(startVPN);
            else
                context.startService(startVPN);
        }
    }
	
	public static void stopNetFreeMX(Context context) {
		Intent stopTunnel = new Intent(NetFreeMXService.TUNNEL_SSH_STOP_SERVICE);
		LocalBroadcastManager.getInstance(context)
			.sendBroadcast(stopTunnel);
	}
}
