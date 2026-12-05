package com.google.android.gms.internal.measurement;

import com.google.common.base.n;
import com.google.common.base.q;

/* JADX INFO: loaded from: classes4.dex */
public final class zzqt implements q {
    private static zzqt zza = new zzqt();
    private final q zzb = n.e(new zzqv());

    public static boolean zza() {
        return ((zzqw) zza.get()).zza();
    }

    public static boolean zzb() {
        return ((zzqw) zza.get()).zzb();
    }

    @Override // java.util.function.Supplier
    public final /* synthetic */ Object get() {
        return (zzqw) this.zzb.get();
    }
}
