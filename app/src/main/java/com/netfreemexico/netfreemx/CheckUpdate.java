package com.netfreemexico.netfreemx;
import android.content.Context;
import com.google.android.play.core.appupdate.AppUpdateManager;
import com.google.android.play.core.appupdate.AppUpdateInfo;
import com.google.android.play.core.appupdate.AppUpdateManager;
import com.google.android.play.core.appupdate.AppUpdateManagerFactory;
import com.google.android.play.core.install.InstallStateUpdatedListener;
import com.google.android.play.core.install.model.AppUpdateType;
import com.google.android.play.core.install.model.InstallStatus;
import com.google.android.play.core.install.model.UpdateAvailability;
import com.google.android.play.core.tasks.Task;
import android.annotation.*;
import android.content.Intent;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import android.content.IntentSender;

public class CheckUpdate {
    private Context mContext;
    //private AppUpdateManager appUpdateManager;
    public static int UPDATE_CODE = 22;
    
    public CheckUpdate (Context c) {
        mContext = c;
        //AppUpdateManager appUpdateManager;
    }
    
    /**public void Verificar() {
        AppUpdateManager appUpdateManager;
        appUpdateManager = AppUpdateManagerFactory.create(mContext);
		Task<AppUpdateInfo> task = appUpdateManager.getAppUpdateInfo();
		task.addOnSuccessListener(appUpdateInfo -> {

			if (appUpdateInfo.updateAvailability() == UpdateAvailability.UPDATE_AVAILABLE
					&& appUpdateInfo.isUpdateTypeAllowed(AppUpdateType.IMMEDIATE)
			) {

				try {
					appUpdateManager.startUpdateFlowForResult(appUpdateInfo, AppUpdateType.IMMEDIATE,
							mContext,
							UPDATE_CODE
					);
				} catch (IntentSender.SendIntentException e) {
					e.printStackTrace();
					//Log.d("updateerror", "onSuccess: " + e.toString());
				}
			}
		});

		appUpdateManager.registerListener(listener);
    }
    
    @Override
	protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
		super.onActivityResult(requestCode, resultCode, data);
		if (requestCode == UPDATE_CODE){
			if (resultCode != RESULT_OK){
			}
		}
	}**/
}
