package com.netfreemexico.netfreemx.listener;

public interface OnUpdateImageListener {
    void onSuccess(String message, String url);
    void onError(String error);
}
