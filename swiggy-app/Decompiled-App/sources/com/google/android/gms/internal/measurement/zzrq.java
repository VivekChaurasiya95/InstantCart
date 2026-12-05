package com.google.android.gms.internal.measurement;

import com.google.common.base.n;
import com.google.common.base.q;

/* JADX INFO: loaded from: classes4.dex */
public final class zzrq implements q {
    private static zzrq zza = new zzrq();
    private final q zzb = n.e(new zzrs());

    public static boolean zza() {
        return ((zzrp) zza.get()).zza();
    }

    public static boolean zzb() {
        return ((zzrp) zza.get()).zzb();
    }

    @Override // java.util.function.Supplier
    public final /* synthetic */ Object get() {
        return (zzrp) this.zzb.get();
    }
}
