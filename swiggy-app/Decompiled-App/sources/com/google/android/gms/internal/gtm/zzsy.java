package com.google.android.gms.internal.gtm;

import retrofit2.b;

/* JADX INFO: loaded from: classes4.dex */
final class zzsy extends zzti {
    boolean zza;
    final /* synthetic */ Object zzb;

    public zzsy(Object obj) {
        this.zzb = obj;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return !this.zza;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.zza) {
            b.a();
            return null;
        }
        this.zza = true;
        return this.zzb;
    }
}
