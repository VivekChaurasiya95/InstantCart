package com.google.android.gms.internal.measurement;

import com.google.common.base.n;
import com.google.common.base.q;

/* JADX INFO: loaded from: classes4.dex */
public final class zzrf implements q {
    private static zzrf zza = new zzrf();
    private final q zzb = n.e(new zzrh());

    public static double zza() {
        return ((zzri) zza.get()).zza();
    }

    public static long zzb() {
        return ((zzri) zza.get()).zzb();
    }

    public static long zzc() {
        return ((zzri) zza.get()).zzc();
    }

    public static long zzd() {
        return ((zzri) zza.get()).zzd();
    }

    public static String zze() {
        return ((zzri) zza.get()).zze();
    }

    public static boolean zzf() {
        return ((zzri) zza.get()).zzf();
    }

    @Override // java.util.function.Supplier
    public final /* synthetic */ Object get() {
        return (zzri) this.zzb.get();
    }
}
