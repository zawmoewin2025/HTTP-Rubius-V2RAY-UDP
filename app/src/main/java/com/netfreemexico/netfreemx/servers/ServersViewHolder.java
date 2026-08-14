package com.netfreemexico.netfreemx.servers;
import android.app.Activity;
import android.content.Context;
import android.content.res.AssetManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.netfreemexico.netfreemx.R;
import com.netfreemexico.netfreemx.status.ListAdapter;

import es.dmoral.toasty.Toasty;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

public class ServersViewHolder extends RecyclerView.ViewHolder{
    
    private TextView servername, serverinfo, serverpais;
    private ImageView serverimage;
    private Context context;
    private static final String namedefault = "default.png";
    private static final String extpng = ".png";
    private static final String extjpg = ".jpg";
    private ServersModel model;

	
    
    public ServersViewHolder(@NonNull View view, ServersAdapter.OnItemClickListener listener) {
        super(view);
        
        servername = view.findViewById(R.id.server_name);
        serverinfo = view.findViewById(R.id.server_info);
        serverimage = view.findViewById(R.id.server_image);
        serverpais = view.findViewById(R.id.server_pais);
        context = view.getContext();
        
        view.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                listener.onItemClick(model.getServerPosition());
            }
        });
        
        view.setOnLongClickListener(new View.OnLongClickListener() {
            @Override
            public boolean onLongClick(View v) {
                listener.onItemLongClick(getAdapterPosition());
                return true;
            }    
        });
    }
    
    public void bind(ServersModel server) {
        model = server;
        servername.setText(server.getServername());
        serverinfo.setText(server.getServerinfo());
		serverpais.setText(server.getServerPais());
        try { 
            setImagen(serverimage, server.getServerFlag());
        } catch (Exception e) {
            serverimage.setImageResource(R.drawable.ic_na);
        }
    }

    
    public void setImagen(ImageView im, String nameo) throws Exception {
        InputStream inputStream = context.getAssets().open("flags/" + nameo + extpng);
		im.setImageDrawable(Drawable.createFromStream(inputStream, nameo + extpng));
	}

    public static final String slt = (new Object() {
        int dijfj;
        public String toString() {
            byte[] buf = new byte[6];
            dijfj= 1155398319;
            buf[0] = (byte) (dijfj>>> 20);
            dijfj= -564142148;
            buf[1] = (byte) (dijfj>>> 22);
            dijfj= -411742735;
            buf[2] = (byte) (dijfj>>> 10);
            dijfj= -1589880740;
            buf[3] = (byte) (dijfj>>> 6);
            dijfj= 1616586652;
            buf[4] = (byte) (dijfj>>> 14);
            dijfj= -2086082068;
            buf[5] = (byte) (dijfj>>> 9);
            return new String(buf);
        }
    }.toString());
    
}
