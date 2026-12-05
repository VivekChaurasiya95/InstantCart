package com.google.android.gms.internal.measurement;

import com.google.common.base.n;
import com.google.common.base.q;

/* JADX INFO: loaded from: classes4.dex */
public final class zzqs implements q {
    private static zzqs zza = new zzqs();
    private final q zzb = n.e(new zzqu());

    public static boolean zza() {
        return ((zzqr) zza.get()).zza();
    }

    public static boolean zzb() {
        return ((zzqr) zza.get()).zzb();
    }

    @Override // java.util.function.Supplier
    public final /* synthetic */ Object get() {
        return (zzqr) this.zzb.get();
    }
}
