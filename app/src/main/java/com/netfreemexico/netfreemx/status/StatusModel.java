package com.netfreemexico.netfreemx.status;


import androidx.annotation.NonNull;

public class StatusModel {
    private String servename;
    private int conectados = 0;
    private String serverurl;
    
    public StatusModel() {
        
    }
    
    @NonNull
    public String getServerURL() {
        return this.serverurl;
    }
    
    public void setServerURL(String url) {
        this.serverurl = url;
    }
    
    @NonNull
    public String getServename() {
        return this.servename;
    }

    public void setServename(String name) {
        this.servename = name;
    }

    @NonNull
    public int getConectados() {
        return this.conectados;
    }

    public void setConectados(int usuarios) {
        this.conectados = usuarios;
    }
}
