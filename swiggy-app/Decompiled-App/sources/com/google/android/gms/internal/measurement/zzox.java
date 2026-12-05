package com.google.android.gms.internal.measurement;

import com.google.common.base.n;
import com.google.common.base.q;

/* JADX INFO: loaded from: classes4.dex */
public final class zzox implements q {
    private static zzox zza = new zzox();
    private final q zzb = n.e(new zzoz());

    public static boolean zza() {
        return ((zzpa) zza.get()).zza();
    }

    public static boolean zzb() {
        return ((zzpa) zza.get()).zzb();
    }

    public static boolean zzc() {
        return ((zzpa) zza.get()).zzc();
    }

    @Override // java.util.function.Supplier
    public final /* synthetic */ Object get() {
        return (zzpa) this.zzb.get();
    }
}
