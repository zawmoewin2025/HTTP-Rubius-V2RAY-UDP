package com.netfreemexico.netfreemx.listener;

public interface OnResponseListener {
    void onSuccess(String result);
    void onError(String error);
}
