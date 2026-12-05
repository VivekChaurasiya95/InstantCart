package com.google.android.gms.measurement.internal;

import android.content.SharedPreferences;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class c2 implements SharedPreferences.OnSharedPreferenceChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ x1 f21363a;

    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
    public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
        x1 x1Var = this.f21363a;
        x1Var.getClass();
        if ("IABTCF_TCString".equals(str)) {
            x1Var.zzj().o.b("IABTCF_TCString change picked up in listener.");
            e2 e2Var = x1Var.v;
            com.google.android.gms.common.internal.c0.i(e2Var);
            e2Var.b(500L);
        }
    }
}
