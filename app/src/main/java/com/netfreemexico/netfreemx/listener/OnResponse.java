package com.netfreemexico.netfreemx.listener;

public interface OnResponse {
    void onSuccess(int dias, String fecha);
    void onException(String error);
    void onError(String error);
    void onNotActive(String message);
}
