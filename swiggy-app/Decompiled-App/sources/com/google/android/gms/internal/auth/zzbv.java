package com.google.android.gms.internal.auth;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.r;
import com.google.android.gms.common.internal.c0;

/* JADX INFO: loaded from: classes4.dex */
public final class zzbv implements r {
    private final Status zza;
    private final String zzb;

    public zzbv(Status status) {
        c0.i(status);
        this.zza = status;
        this.zzb = "";
    }

    public final String getSpatulaHeader() {
        return this.zzb;
    }

    @Override // com.google.android.gms.common.api.r
    public final Status getStatus() {
        return this.zza;
    }

    public zzbv(String str) {
        c0.i(str);
        this.zzb = str;
        this.zza = Status.f20586e;
    }
}
