package com.google.android.gms.internal.measurement;

import com.google.common.base.n;
import com.google.common.base.q;

/* JADX INFO: loaded from: classes4.dex */
public final class zzqn implements q {
    private static zzqn zza = new zzqn();
    private final q zzb = n.e(new zzqp());

    public static boolean zza() {
        return ((zzqq) zza.get()).zza();
    }

    public static boolean zzb() {
        return ((zzqq) zza.get()).zzb();
    }

    public static boolean zzc() {
        return ((zzqq) zza.get()).zzc();
    }

    @Override // java.util.function.Supplier
    public final /* synthetic */ Object get() {
        return (zzqq) this.zzb.get();
    }
}
