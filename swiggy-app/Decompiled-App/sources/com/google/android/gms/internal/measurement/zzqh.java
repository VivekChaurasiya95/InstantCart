package com.google.android.gms.internal.measurement;

import com.google.common.base.n;
import com.google.common.base.q;

/* JADX INFO: loaded from: classes4.dex */
public final class zzqh implements q {
    private static zzqh zza = new zzqh();
    private final q zzb = n.e(new zzqj());

    public static boolean zza() {
        return ((zzqk) zza.get()).zza();
    }

    public static boolean zzb() {
        return ((zzqk) zza.get()).zzb();
    }

    @Override // java.util.function.Supplier
    public final /* synthetic */ Object get() {
        return (zzqk) this.zzb.get();
    }
}
