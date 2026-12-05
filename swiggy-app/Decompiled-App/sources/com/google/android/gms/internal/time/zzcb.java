package com.google.android.gms.internal.time;

/* JADX INFO: loaded from: classes4.dex */
public final class zzcb {
    private final String zza;

    private zzcb(String str) {
        this.zza = str;
    }

    public static zzcb zza(String str) {
        return new zzcb(str);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof zzcb) {
            return this.zza.equals(((zzcb) obj).zza);
        }
        return false;
    }

    public final int hashCode() {
        return this.zza.hashCode();
    }

    public final String toString() {
        return this.zza;
    }
}
