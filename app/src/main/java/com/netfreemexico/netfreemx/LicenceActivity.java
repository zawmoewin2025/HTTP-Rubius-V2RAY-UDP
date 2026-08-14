package com.netfreemexico.netfreemx;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class LicenceActivity extends Fragment {
    private int a;

    public static LicenceActivity newInstance(int i) {
        LicenceActivity licenceActivity = new LicenceActivity();
        Bundle bundle = new Bundle();
        bundle.putInt("layoutResId", i);
        licenceActivity.setArguments(bundle);
        return licenceActivity;
    }

    public void onCreate(@Nullable Bundle bundle) {
        LicenceActivity.super.onCreate(bundle);
        if (getArguments() != null && getArguments().containsKey("layoutResId")) {
            this.a = getArguments().getInt("layoutResId");
        }
    }

    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(this.a, viewGroup, false);
    }
}