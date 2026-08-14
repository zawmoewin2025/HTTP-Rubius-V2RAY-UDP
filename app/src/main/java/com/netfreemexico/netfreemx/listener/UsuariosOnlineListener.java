package com.netfreemexico.netfreemx.listener;

public interface UsuariosOnlineListener {
    void onSuccess(int conectados);
    void onError(String error);
}
