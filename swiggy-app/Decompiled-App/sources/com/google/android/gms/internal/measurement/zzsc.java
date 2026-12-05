package com.google.android.gms.internal.measurement;

import com.google.common.base.n;
import com.google.common.base.q;

/* JADX INFO: loaded from: classes4.dex */
public final class zzsc implements q {
    private static zzsc zza = new zzsc();
    private final q zzb = n.e(new zzsd());

    public static boolean zza() {
        return ((zzsb) zza.get()).zza();
    }

    @Override // java.util.function.Supplier
    public final /* synthetic */ Object get() {
        return (zzsb) this.zzb.get();
    }
}
