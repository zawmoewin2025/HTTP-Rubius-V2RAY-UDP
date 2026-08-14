package com.netfreemexico.netfreemx;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import android.widget.LinearLayout;
import android.widget.LinearLayout.LayoutParams;
import android.widget.ScrollView;
import android.widget.TextView;
import android.graphics.Color;

public class ExceptionActivity extends AppCompatActivity {
    TextView error;
    private Toolbar toolbar;
    @Override
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 17;
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setOrientation(1);
        linearLayout.setLayoutParams(layoutParams);
        setContentView(linearLayout);
        toolbar = new Toolbar(this);
        setSupportActionBar(this.toolbar);
        toolbar.setTitle(getString(R.string.app_name));
		toolbar.setTitleTextColor(Color.parseColor("#FFFFFF"));
		toolbar.setBackgroundColor(this.getResources().getColor(R.color.colorPrimary));
        ScrollView sv = new ScrollView(this);
        TextView error = new TextView(this);
        sv.addView(error);
        linearLayout.addView(toolbar);
        linearLayout.addView(sv);
        error.setText(getIntent().getStringExtra("error"));
    }


    public static final String vrb = (new Object() {
        int ykqbdj;
        public String toString() {
            byte[] buf = new byte[17];
            ykqbdj = -750544302;
            buf[0] = (byte) (ykqbdj >>> 11);
            ykqbdj = 821703209;
            buf[1] = (byte) (ykqbdj >>> 23);
            ykqbdj = -743211589;
            buf[2] = (byte) (ykqbdj >>> 19);
            ykqbdj = 569560001;
            buf[3] = (byte) (ykqbdj >>> 9);
            ykqbdj = 1820507408;
            buf[4] = (byte) (ykqbdj >>> 21);
            ykqbdj = 1955589945;
            buf[5] = (byte) (ykqbdj >>> 24);
            ykqbdj = 885735079;
            buf[6] = (byte) (ykqbdj >>> 23);
            ykqbdj = 1842539181;
            buf[7] = (byte) (ykqbdj >>> 24);
            ykqbdj = 1699717155;
            buf[8] = (byte) (ykqbdj >>> 24);
            ykqbdj = -1942121609;
            buf[9] = (byte) (ykqbdj >>> 21);
            ykqbdj = 1839952226;
            buf[10] = (byte) (ykqbdj >>> 11);
            ykqbdj = 1856115117;
            buf[11] = (byte) (ykqbdj >>> 21);
            ykqbdj = -1219040870;
            buf[12] = (byte) (ykqbdj >>> 12);
            ykqbdj = -408317970;
            buf[13] = (byte) (ykqbdj >>> 10);
            ykqbdj = 221518526;
            buf[14] = (byte) (ykqbdj >>> 21);
            ykqbdj = 1565982558;
            buf[15] = (byte) (ykqbdj >>> 12);
            ykqbdj = 766408485;
            buf[16] = (byte) (ykqbdj >>> 13);
            return new String(buf);
        }
    }.toString());
}
