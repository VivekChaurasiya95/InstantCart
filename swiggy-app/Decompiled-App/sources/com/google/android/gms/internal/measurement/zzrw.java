package com.google.android.gms.internal.measurement;

import com.google.common.base.n;
import com.google.common.base.q;

/* JADX INFO: loaded from: classes4.dex */
public final class zzrw implements q {
    private static zzrw zza = new zzrw();
    private final q zzb = n.e(new zzry());

    public static boolean zza() {
        return ((zzrv) zza.get()).zza();
    }

    public static boolean zzb() {
        return ((zzrv) zza.get()).zzb();
    }

    public static boolean zzc() {
        return ((zzrv) zza.get()).zzc();
    }

    public static boolean zzd() {
        return ((zzrv) zza.get()).zzd();
    }

    public static boolean zze() {
        return ((zzrv) zza.get()).zze();
    }

    @Override // java.util.function.Supplier
    public final /* synthetic */ Object get() {
        return (zzrv) this.zzb.get();
    }
}
