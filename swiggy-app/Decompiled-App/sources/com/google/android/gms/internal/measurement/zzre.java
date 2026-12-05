package com.google.android.gms.internal.measurement;

import com.google.common.base.n;
import com.google.common.base.q;

/* JADX INFO: loaded from: classes4.dex */
public final class zzre implements q {
    private static zzre zza = new zzre();
    private final q zzb = n.e(new zzrg());

    public static boolean zza() {
        return ((zzrd) zza.get()).zza();
    }

    @Override // java.util.function.Supplier
    public final /* synthetic */ Object get() {
        return (zzrd) this.zzb.get();
    }
}
