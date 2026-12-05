package com.google.android.gms.internal.measurement;

import com.google.common.base.n;
import com.google.common.base.q;

/* JADX INFO: loaded from: classes4.dex */
public final class zzpv implements q {
    private static zzpv zza = new zzpv();
    private final q zzb = n.e(new zzpx());

    public static boolean zza() {
        return ((zzpy) zza.get()).zza();
    }

    public static boolean zzb() {
        return ((zzpy) zza.get()).zzb();
    }

    public static boolean zzc() {
        return ((zzpy) zza.get()).zzc();
    }

    @Override // java.util.function.Supplier
    public final /* synthetic */ Object get() {
        return (zzpy) this.zzb.get();
    }
}
