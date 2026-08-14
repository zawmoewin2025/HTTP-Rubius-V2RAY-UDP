package com.netfreemexico.netfreemx.status;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.netfreemexico.netfreemx.R;

public class StatusViewHolder extends RecyclerView.ViewHolder{
    private TextView servername;
    private TextView conectados;
    
    public StatusViewHolder(@NonNull View itemView) {
        super(itemView);
        servername = itemView.findViewById(R.id.status_servername);
        conectados = itemView.findViewById(R.id.status_conectados);
    }

    public void bind(StatusModel appModel) {
        servername.setText(appModel.getServename());
        conectados.setText(String.valueOf(appModel.getConectados()));
    }
}
