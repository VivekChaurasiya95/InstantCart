package com.google.android.gms.internal.measurement;

import com.google.common.base.n;
import com.google.common.base.q;

/* JADX INFO: loaded from: classes4.dex */
public final class zzpc implements q {
    private static zzpc zza = new zzpc();
    private final q zzb = n.e(new zzpe());

    public static long zza() {
        return ((zzpb) zza.get()).zza();
    }

    @Override // java.util.function.Supplier
    public final /* synthetic */ Object get() {
        return (zzpb) this.zzb.get();
    }
}
