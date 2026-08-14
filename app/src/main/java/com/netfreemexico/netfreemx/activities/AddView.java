package com.netfreemexico.netfreemx.activities;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import android.widget.TextView;

import com.netfreemexico.netfreemx.R;
import com.netfreemexico.netfreemx.status.ListAdapter;
import com.netfreemexico.netfreemx.util.ConfigUtil;

import org.json.JSONException;
import org.json.JSONObject;

import java.io.InputStream;

public class AddView {

    public static void setMainView(Context context, int position, TextView servername, TextView serverinfo, TextView serverpais, ImageView serverimage) {
        try {
            ConfigUtil config = new ConfigUtil(context);
            JSONObject object = config.getServersArray().getJSONObject(position);
            String nombre = object.getString("Name");
            String info = object.getString("sInfo");
            String pais = object.getString("sPais");
            String flag = object.getString("FLAG");
            try {
                String operatorname = flag;
                servername.setText(nombre);
                serverpais.setText(pais);
                serverinfo.setText(info);
                setImagen(serverimage, operatorname, context);
            } catch (Exception e) {
                serverimage.setImageResource(R.drawable.defaultimg);
            }

        } catch(JSONException e) {

        }
    }

    public static void setImagen(ImageView im, String nameo, Context c) throws Exception {
        InputStream inputStream = c.getAssets().open("flags/" + nameo + ".png");
        im.setImageDrawable(Drawable.createFromStream(inputStream, nameo + ".png"));
    }
}
