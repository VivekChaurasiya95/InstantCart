package com.google.android.gms.internal.measurement;

import com.google.common.base.n;
import com.google.common.base.q;

/* JADX INFO: loaded from: classes4.dex */
public final class zzqy implements q {
    private static zzqy zza = new zzqy();
    private final q zzb = n.e(new zzra());

    public static boolean zza() {
        return ((zzqx) zza.get()).zza();
    }

    public static boolean zzb() {
        return ((zzqx) zza.get()).zzb();
    }

    @Override // java.util.function.Supplier
    public final /* synthetic */ Object get() {
        return (zzqx) this.zzb.get();
    }
}
