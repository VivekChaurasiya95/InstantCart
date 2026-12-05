package com.google.android.gms.common.api.internal;

import com.google.android.gms.internal.base.zao;

/* JADX INFO: loaded from: classes.dex */
public final class b0 implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h f20601a;

    public b0(h hVar) {
        this.f20601a = hVar;
    }

    @Override // com.google.android.gms.common.api.internal.b
    public final void onBackgroundStateChanged(boolean z) {
        Boolean boolValueOf = Boolean.valueOf(z);
        zao zaoVar = this.f20601a.n;
        zaoVar.sendMessage(zaoVar.obtainMessage(1, boolValueOf));
    }
}
