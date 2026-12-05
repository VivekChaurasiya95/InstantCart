package com.google.android.gms.internal.measurement;

import com.google.common.base.n;
import com.google.common.base.q;

/* JADX INFO: loaded from: classes4.dex */
public final class zzqa implements q {
    private static zzqa zza = new zzqa();
    private final q zzb = n.e(new zzqc());

    public static boolean zza() {
        return ((zzpz) zza.get()).zza();
    }

    public static boolean zzb() {
        return ((zzpz) zza.get()).zzb();
    }

    public static boolean zzc() {
        return ((zzpz) zza.get()).zzc();
    }

    @Override // java.util.function.Supplier
    public final /* synthetic */ Object get() {
        return (zzpz) this.zzb.get();
    }
}
