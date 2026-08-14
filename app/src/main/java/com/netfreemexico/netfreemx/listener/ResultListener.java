package com.netfreemexico.netfreemx.listener;

public interface ResultListener {
    void onSuccess(String data, boolean result);
    void onError(Exception e);
}
