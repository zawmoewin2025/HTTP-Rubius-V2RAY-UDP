package com.netfreemexico.netfreemx.util;

import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;

import androidx.appcompat.app.AlertDialog;

import com.netfreemexico.netfreemx.NetFreeMXMainActivity;
import com.netfreemexico.netfreemx.R;

public class DialogUtils {
    private Activity activity;
    private Context context;
    private AlertDialog loading, success;

    public DialogUtils(Context context, Activity activity) {
        this.context = context;
        this.activity = activity;
    }

    public void dialogsuccess() {

    }

    public void dialogerror() {
        LayoutInflater inflater = (LayoutInflater) activity.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
        View inflate = inflater.inflate(R.layout.erroranuncio, null);
        AlertDialog.Builder builer = new AlertDialog.Builder(context);
        builer.setView(inflate);
        ImageView no = inflate.findViewById(R.id.hadsButton2);
        AlertDialog errorad;
        errorad = builer.create();
        errorad.setCanceledOnTouchOutside(false);
        errorad.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
        errorad.getWindow().setGravity(Gravity.NO_GRAVITY);
        errorad.show();
        no.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                {
                    if (errorad != null){
                        errorad.dismiss();
                    }

                }

            }});
    }

    public void dialogloading() {
        View inflate = LayoutInflater.from(context).inflate(R.layout.anunciorecompensa, null);
        AlertDialog.Builder builer = new AlertDialog.Builder(context);
        builer.setView(inflate);
        loading = builer.create();
        loading.setCanceledOnTouchOutside(false);
        loading.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
        loading.getWindow().setGravity(Gravity.CENTER);
        loading.show();
    }

    public void hideloading() {
        if (loading != null) {
            loading.dismiss();
        }
    }
}
