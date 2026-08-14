package com.netfreemexico.netfreemx.listener;

public interface ReplacerListener {
    void onReplacing(String result);
    void onReplaced(String result, int replaced);
    void onError(String error);
    void onNotFilesFound(String result, String error);
    void onProgressSearched(int searched);
    void onProgressReplaced(int replaced);
}
