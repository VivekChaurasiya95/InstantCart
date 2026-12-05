package com.google.android.gms.internal.ads;

import defpackage.w;

/* JADX INFO: loaded from: classes4.dex */
final class zzfvx implements zzfvu {
    private static final zzfvu zza = new zzfvu() { // from class: com.google.android.gms.internal.ads.zzfvw
        @Override // com.google.android.gms.internal.ads.zzfvu
        public final Object zza() {
            throw new IllegalStateException();
        }
    };
    private final zzfwb zzb = new zzfwb();
    private volatile zzfvu zzc;
    private Object zzd;

    public zzfvx(zzfvu zzfvuVar) {
        this.zzc = zzfvuVar;
    }

    public final String toString() {
        Object objD = this.zzc;
        if (objD == zza) {
            objD = w.D("<supplier that returned ", String.valueOf(this.zzd), ">");
        }
        return w.D("Suppliers.memoize(", String.valueOf(objD), ")");
    }

    @Override // com.google.android.gms.internal.ads.zzfvu
    public final Object zza() {
        zzfvu zzfvuVar = this.zzc;
        zzfvu zzfvuVar2 = zza;
        if (zzfvuVar != zzfvuVar2) {
            synchronized (this.zzb) {
                try {
                    if (this.zzc != zzfvuVar2) {
                        Object objZza = this.zzc.zza();
                        this.zzd = objZza;
                        this.zzc = zzfvuVar2;
                        return objZza;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.zzd;
    }
}
