package com.netfreemexico.netfreemx.listener;

public interface ConnectionListener {
    void onError(String error);
    void onExpired(String message);
    void onSuccess(int dias, String fecha);
    void onException(String error);
    void onNotActive(String message);
    void onUpdating(String message);
}
