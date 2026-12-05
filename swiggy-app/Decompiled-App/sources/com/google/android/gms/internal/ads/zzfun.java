package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes.dex */
public abstract class zzfun implements zzfvd {
    public static zzfun zzc(char c2) {
        return new zzfuk(c2);
    }

    @Override // com.google.android.gms.internal.ads.zzfvd
    @Deprecated
    public final /* synthetic */ boolean zza(Object obj) {
        return zzb(((Character) obj).charValue());
    }

    public abstract boolean zzb(char c2);
}
