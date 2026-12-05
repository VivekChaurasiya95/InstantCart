package com.google.android.gms.internal.measurement;

import com.google.common.base.n;
import com.google.common.base.q;

/* JADX INFO: loaded from: classes4.dex */
public final class zzqb implements q {
    private static zzqb zza = new zzqb();
    private final q zzb = n.e(new zzqd());

    public static boolean zza() {
        return ((zzqe) zza.get()).zza();
    }

    public static boolean zzb() {
        return ((zzqe) zza.get()).zzb();
    }

    public static boolean zzc() {
        return ((zzqe) zza.get()).zzc();
    }

    public static boolean zzd() {
        return ((zzqe) zza.get()).zzd();
    }

    @Override // java.util.function.Supplier
    public final /* synthetic */ Object get() {
        return (zzqe) this.zzb.get();
    }
}
