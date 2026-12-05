package com.google.android.gms.internal.gtm;

import defpackage.e;

/* JADX INFO: loaded from: classes4.dex */
public abstract class zzbu extends zzbt {
    private boolean zza;

    public zzbu(zzbx zzbxVar) {
        super(zzbxVar);
    }

    public final void zzV() {
        if (zzX()) {
            return;
        }
        e.f("Not initialized");
    }

    public final void zzW() {
        zzd();
        this.zza = true;
    }

    public final boolean zzX() {
        return this.zza;
    }

    public abstract void zzd();
}
