package com.netfreemexico.netfreemx.listener;

public interface OnLoginListener {
    void onSuccess(String result);
    void onError(String error);
    void onPasswordIncorrect(String message);
}
