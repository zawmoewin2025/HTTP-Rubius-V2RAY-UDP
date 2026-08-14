package com.netfreemexico.netfreemx.listener;

public interface OnUpdateResponse {
    void onSuccess(String result);
    void onError(String error);
    void onLimitReached(String error);
}
