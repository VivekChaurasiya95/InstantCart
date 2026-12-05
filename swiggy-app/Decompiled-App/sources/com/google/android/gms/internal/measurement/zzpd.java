package com.google.android.gms.internal.measurement;

import com.google.common.base.n;
import com.google.common.base.q;

/* JADX INFO: loaded from: classes4.dex */
public final class zzpd implements q {
    private static zzpd zza = new zzpd();
    private final q zzb = n.e(new zzpf());

    public static boolean zza() {
        return ((zzpg) zza.get()).zza();
    }

    public static boolean zzb() {
        return ((zzpg) zza.get()).zzb();
    }

    public static boolean zzc() {
        return ((zzpg) zza.get()).zzc();
    }

    public static boolean zzd() {
        return ((zzpg) zza.get()).zzd();
    }

    public static boolean zze() {
        return ((zzpg) zza.get()).zze();
    }

    @Override // java.util.function.Supplier
    public final /* synthetic */ Object get() {
        return (zzpg) this.zzb.get();
    }
}
