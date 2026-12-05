package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes4.dex */
public final class zzhp {
    private static zzhs zza;

    public static synchronized zzhs zza() {
        try {
            if (zza == null) {
                zza(new zzhr());
            }
        } catch (Throwable th) {
            throw th;
        }
        return zza;
    }

    private static synchronized void zza(zzhs zzhsVar) {
        if (zza == null) {
            zza = zzhsVar;
        } else {
            throw new IllegalStateException("init() already called");
        }
    }
}
