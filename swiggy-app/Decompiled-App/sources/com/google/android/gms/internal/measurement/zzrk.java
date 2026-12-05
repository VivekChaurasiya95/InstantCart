package com.google.android.gms.internal.measurement;

import com.google.common.base.n;
import com.google.common.base.q;

/* JADX INFO: loaded from: classes4.dex */
public final class zzrk implements q {
    private static zzrk zza = new zzrk();
    private final q zzb = n.e(new zzrm());

    public static boolean zza() {
        return ((zzrj) zza.get()).zza();
    }

    @Override // java.util.function.Supplier
    public final /* synthetic */ Object get() {
        return (zzrj) this.zzb.get();
    }
}
