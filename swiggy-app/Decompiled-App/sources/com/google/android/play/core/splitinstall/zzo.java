package com.google.android.play.core.splitinstall;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public enum zzo {
    INSTANCE;

    private static final AtomicReference zzb = new AtomicReference(null);

    public final j zza() {
        return (j) zzb.get();
    }

    public final void zzb(j jVar) {
        zzb.set(jVar);
    }
}
