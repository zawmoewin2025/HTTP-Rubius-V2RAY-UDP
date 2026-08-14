package com.netfreemexico.netfreemx;

import android.content.Intent;
import android.os.Bundle;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import com.github.paolorotolo.appintro.AppIntro;
//import com.netfreemexico.netfreemx.HomeActivity;
import com.netfreemexico.netfreemx.R;

public class IntroActivity extends AppIntro {
    @Override
    public void init(Bundle bundle) {
        
        addSlide(LicenceActivity.newInstance(R.drawable.app_intro1));
        addSlide(LicenceActivity.newInstance(R.drawable.app_intro2));
        addSlide(LicenceActivity.newInstance(R.drawable.app_intro3));
        addSlide(LicenceActivity.newInstance(R.drawable.app_intro4));
        addSlide(LicenceActivity.newInstance(R.drawable.app_intro5));
        
        showStatusBar(true);
        showSkipButton(false);
        setVibrate(true);
        setVibrateIntensity(10);
        
    }
    
    @Override
    public void onSkipPressed() {
        startActivity(new Intent(getApplicationContext(), NetFreeMXMainActivity.class));
        finish();
    }

    @Override
    public void onDonePressed() {
        finish();
    }
}
