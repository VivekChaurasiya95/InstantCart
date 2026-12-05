package com.google.android.gms.internal.measurement;

import com.google.common.base.n;
import com.google.common.base.q;

/* JADX INFO: loaded from: classes4.dex */
public final class zzpo implements q {
    private static zzpo zza = new zzpo();
    private final q zzb = n.e(new zzpq());

    public static boolean zza() {
        return ((zzpn) zza.get()).zza();
    }

    public static boolean zzb() {
        return ((zzpn) zza.get()).zzb();
    }

    @Override // java.util.function.Supplier
    public final /* synthetic */ Object get() {
        return (zzpn) this.zzb.get();
    }
}
