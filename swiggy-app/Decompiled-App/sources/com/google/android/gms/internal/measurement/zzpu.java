package com.google.android.gms.internal.measurement;

import com.google.common.base.n;
import com.google.common.base.q;

/* JADX INFO: loaded from: classes4.dex */
public final class zzpu implements q {
    private static zzpu zza = new zzpu();
    private final q zzb = n.e(new zzpw());

    public static boolean zza() {
        return ((zzpt) zza.get()).zza();
    }

    public static boolean zzb() {
        return ((zzpt) zza.get()).zzb();
    }

    @Override // java.util.function.Supplier
    public final /* synthetic */ Object get() {
        return (zzpt) this.zzb.get();
    }
}
