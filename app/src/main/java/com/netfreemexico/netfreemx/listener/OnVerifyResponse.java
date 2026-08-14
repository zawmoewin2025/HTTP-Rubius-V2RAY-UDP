package com.netfreemexico.netfreemx.listener;

public interface OnVerifyResponse {
    void onSuccess(String result);
    void onError(String error);
}
