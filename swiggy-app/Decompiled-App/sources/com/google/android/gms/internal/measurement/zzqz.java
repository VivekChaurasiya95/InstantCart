package com.google.android.gms.internal.measurement;

import com.google.common.base.n;
import com.google.common.base.q;

/* JADX INFO: loaded from: classes4.dex */
public final class zzqz implements q {
    private static zzqz zza = new zzqz();
    private final q zzb = n.e(new zzrb());

    public static boolean zza() {
        return ((zzrc) zza.get()).zza();
    }

    public static boolean zzb() {
        return ((zzrc) zza.get()).zzb();
    }

    public static boolean zzc() {
        return ((zzrc) zza.get()).zzc();
    }

    @Override // java.util.function.Supplier
    public final /* synthetic */ Object get() {
        return (zzrc) this.zzb.get();
    }
}
