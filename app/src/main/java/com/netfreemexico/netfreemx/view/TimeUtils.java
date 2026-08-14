package com.netfreemexico.netfreemx.view;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.CountDownTimer;
import android.widget.TextView;
import static com.netfreemexico.netfreemx.ExceptionActivity.vrb;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;

import com.netfreemexico.sshservice.NetFreeMXService;
import com.netfreemexico.sshservice.config.Settings;

import java.util.concurrent.TimeUnit;

public class TimeUtils {
    private Context context;
    private Activity activity;
    private SharedPreferences prefs;
    private SharedPreferences.Editor edit;
    private Settings config;
    private TextView maintext;

    private long mTimeLeftInMillis;
    private long saved_ads_time;
    private boolean mTimerRunning;
    private CountDownTimer mCountDownTimer;
    private long mEndTime;
    private boolean mConnected;

    private boolean mTimerEnabled;
    private CountDownTimer mBtnCountDown;

    public TimeUtils(Context context, Activity activity, TextView maintext) {
        this.context = context;
        this.activity = activity;
        this.maintext = maintext;
        config = new Settings(context);
        prefs = config.getPrefsPrivate();
        edit = prefs.edit();
    }

    public void start() {

        if (saved_ads_time == 0) {

            /**NetFreeMXApp.toast(
                    NetFreeMXMainActivity.this,
                    R.color.red,
                    "Su tiempo terminara pronto, por favor agregue tiempo!");**/
            long millisInput = 1 * 300 * 1000;

            setTime(millisInput);
        }

        if (!mTimerRunning) {
            startTimer();
        }

        mConnected = true;
    }

    public void stop() {
        if (mTimerRunning) {
            pauseTimer();
        }

        mConnected = false;
    }

    public void addTime(Long time) {

        //	long time = 3600 * 1000;

        setTime(time);

        if (mTimerRunning) {
            pauseTimer();
        }

        //startTimer();
    }

    public void pauseTimer() {
        mCountDownTimer.cancel();
        mTimerRunning = false;
    }

    private void CargarFondo() {

    }

    private void updatetime() {
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        long days = timeUnit.toDays(mTimeLeftInMillis);
        long hours = timeUnit.toHours(mTimeLeftInMillis) - TimeUnit.DAYS.toHours(timeUnit.toDays(mTimeLeftInMillis));
        long minutes = timeUnit.toMinutes(mTimeLeftInMillis) - TimeUnit.HOURS.toMinutes(timeUnit.toHours(mTimeLeftInMillis));
        long seconds = timeUnit.toSeconds(mTimeLeftInMillis) - TimeUnit.MINUTES.toSeconds(timeUnit.toMinutes(mTimeLeftInMillis));
        String resultString = (days < 10 ? "0"+days: days) + "D" + ":" + (hours < 10 ? "0"+hours: hours)+ "H" +":"+(minutes < 10 ? "0"+minutes: minutes)+ "M" + ":"+ (seconds < 10 ? "0"+seconds: seconds) + "S";
        String Day = days + "D" + ":";
        String Hour = hours + "H" + ":";
        String Minute = minutes + "M" + ":";
        String Second = seconds + "S";
        maintext.setText(Day + Hour + Minute + Second);
        if (mTimeLeftInMillis < 86400000) {
            maintext.setText(Hour + Minute + Second);
        }
        if (mTimeLeftInMillis < 3600000) {
            maintext.setText(Minute + Second);
        }
        if (mTimeLeftInMillis < 60000) {
            maintext.setText(Second);
        }
        if (mTimeLeftInMillis < 1000 && Day.equals("0D:") && Hour.equals("0H:") && Minute.equals("0M:") && Second.equals("0S")) {
            maintext.setText("Sin Tiempo");
        }
        if (mTimeLeftInMillis < 0 && Day.equals("0D:") && Hour.equals("0H:") && Minute.equals("0M:") && Second.equals("0S")) {
            maintext.setText("Sin Tiempo");
        }
    }

    public void setTime(long milliseconds) {

        saved_ads_time = mTimeLeftInMillis + milliseconds;
        mTimeLeftInMillis = saved_ads_time;
        updatetime();
    }

    private void saveTime() {
        edit.putLong(vrb, mTimeLeftInMillis);
        edit.apply();
    }

    public void resumeTime() {
        if (!mTimerEnabled) {
            long saved_time = prefs.getLong(vrb, 0);
            setTime(saved_time);
            mTimerEnabled = true;
        }
    }

    public void startTimer() {
        mEndTime = System.currentTimeMillis() + mTimeLeftInMillis;
        mCountDownTimer =
                new CountDownTimer(mTimeLeftInMillis, 1000) {

                    @Override
                    public void onTick(long millisUntilFinished) {
                        mTimeLeftInMillis = millisUntilFinished;
                        saveTime();
                        updatetime();
                    }

                    @Override
                    public void onFinish() {
                        mTimerRunning = false;
                        pauseTimer();
                        saved_ads_time = 0;

                        // Code for auto stop vpn (sockshtttp)

                        Intent stopVPN = new Intent(NetFreeMXService.TUNNEL_SSH_STOP_SERVICE);
                        LocalBroadcastManager.getInstance(context)
                                .sendBroadcast(stopVPN);

                        /**NetFreeMXApp.toast(
                                NetFreeMXMainActivity.this,
                                R.color.red,
                                "Tiempo expirado, Por Favor Agrega Tiempo!");**/
                    }
                }.start();
        mTimerRunning = true;
    }
}
