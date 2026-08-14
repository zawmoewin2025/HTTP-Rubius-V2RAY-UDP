package com.netfreemexico.netfreemx.status;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import com.netfreemexico.netfreemx.R;

public class StatusAdapter extends RecyclerView.Adapter<StatusViewHolder>{
    private List<StatusModel> statusmodel;
    
    public StatusAdapter(List<StatusModel> statusmodel) {
        this.statusmodel = statusmodel;
    }

    
    @NonNull
    @Override
    public StatusViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View itemView = LayoutInflater.from(parent.getContext()).inflate(R.layout.servers_status_item, parent, false);
        return new StatusViewHolder(itemView);
    }

    @Override
    public void onBindViewHolder(@NonNull StatusViewHolder holder, int position) {
        StatusModel appModel = statusmodel.get(position);
        holder.bind(appModel);
    }

    @Override
    public int getItemCount() {
        return statusmodel.size();
    }
}
