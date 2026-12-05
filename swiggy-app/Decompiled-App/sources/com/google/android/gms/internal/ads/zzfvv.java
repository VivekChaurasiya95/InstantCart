package com.google.android.gms.internal.ads;

import defpackage.w;
import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
final class zzfvv implements Serializable, zzfvu {
    final zzfvu zza;
    volatile transient boolean zzb;
    transient Object zzc;
    private final transient zzfwb zzd = new zzfwb();

    public zzfvv(zzfvu zzfvuVar) {
        this.zza = zzfvuVar;
    }

    public final String toString() {
        return w.D("Suppliers.memoize(", (this.zzb ? w.D("<supplier that returned ", String.valueOf(this.zzc), ">") : this.zza).toString(), ")");
    }

    @Override // com.google.android.gms.internal.ads.zzfvu
    public final Object zza() {
        if (!this.zzb) {
            synchronized (this.zzd) {
                try {
                    if (!this.zzb) {
                        Object objZza = this.zza.zza();
                        this.zzc = objZza;
                        this.zzb = true;
                        return objZza;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.zzc;
    }
}
