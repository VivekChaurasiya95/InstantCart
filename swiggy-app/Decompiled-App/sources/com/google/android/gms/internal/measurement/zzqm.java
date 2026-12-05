package com.google.android.gms.internal.measurement;

import com.google.common.base.n;
import com.google.common.base.q;

/* JADX INFO: loaded from: classes4.dex */
public final class zzqm implements q {
    private static zzqm zza = new zzqm();
    private final q zzb = n.e(new zzqo());

    public static boolean zza() {
        return ((zzql) zza.get()).zza();
    }

    @Override // java.util.function.Supplier
    public final /* synthetic */ Object get() {
        return (zzql) this.zzb.get();
    }
}
