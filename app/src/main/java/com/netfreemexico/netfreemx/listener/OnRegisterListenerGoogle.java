package com.netfreemexico.netfreemx.listener;

public interface OnRegisterListenerGoogle {
    void onSuccess(String result, boolean verify);
    void onError(String error);
}
