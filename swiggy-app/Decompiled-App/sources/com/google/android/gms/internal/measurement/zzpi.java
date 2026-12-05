package com.google.android.gms.internal.measurement;

import com.google.common.base.n;
import com.google.common.base.q;

/* JADX INFO: loaded from: classes4.dex */
public final class zzpi implements q {
    private static zzpi zza = new zzpi();
    private final q zzb = n.e(new zzpk());

    public static boolean zza() {
        return ((zzph) zza.get()).zza();
    }

    public static boolean zzb() {
        return ((zzph) zza.get()).zzb();
    }

    public static boolean zzc() {
        return ((zzph) zza.get()).zzc();
    }

    @Override // java.util.function.Supplier
    public final /* synthetic */ Object get() {
        return (zzph) this.zzb.get();
    }
}
