package com.google.android.gms.internal.measurement;

import com.google.common.base.n;
import com.google.common.base.q;

/* JADX INFO: loaded from: classes4.dex */
public final class zzrr implements q {
    private static zzrr zza = new zzrr();
    private final q zzb = n.e(new zzrt());

    public static boolean zza() {
        return ((zzru) zza.get()).zza();
    }

    public static boolean zzb() {
        return ((zzru) zza.get()).zzb();
    }

    @Override // java.util.function.Supplier
    public final /* synthetic */ Object get() {
        return (zzru) this.zzb.get();
    }
}
