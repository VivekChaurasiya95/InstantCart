package com.google.android.gms.internal.measurement;

import com.google.common.base.n;
import com.google.common.base.q;

/* JADX INFO: loaded from: classes4.dex */
public final class zzqg implements q {
    private static zzqg zza = new zzqg();
    private final q zzb = n.e(new zzqi());

    public static boolean zza() {
        return ((zzqf) zza.get()).zza();
    }

    @Override // java.util.function.Supplier
    public final /* synthetic */ Object get() {
        return (zzqf) this.zzb.get();
    }
}
