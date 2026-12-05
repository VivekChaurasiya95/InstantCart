package com.google.android.gms.internal.measurement;

import com.google.common.base.n;
import com.google.common.base.q;

/* JADX INFO: loaded from: classes4.dex */
public final class zzor implements q {
    private static zzor zza = new zzor();
    private final q zzb = n.e(new zzot());

    public static boolean zza() {
        return ((zzou) zza.get()).zza();
    }

    @Override // java.util.function.Supplier
    public final /* synthetic */ Object get() {
        return (zzou) this.zzb.get();
    }
}
