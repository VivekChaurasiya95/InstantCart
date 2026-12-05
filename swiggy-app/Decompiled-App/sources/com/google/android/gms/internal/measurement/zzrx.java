package com.google.android.gms.internal.measurement;

import com.google.common.base.n;
import com.google.common.base.q;

/* JADX INFO: loaded from: classes4.dex */
public final class zzrx implements q {
    private static zzrx zza = new zzrx();
    private final q zzb = n.e(new zzrz());

    public static boolean zza() {
        return ((zzsa) zza.get()).zza();
    }

    public static boolean zzb() {
        return ((zzsa) zza.get()).zzb();
    }

    @Override // java.util.function.Supplier
    public final /* synthetic */ Object get() {
        return (zzsa) this.zzb.get();
    }
}
