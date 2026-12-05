package com.google.android.gms.internal.gtm;

import com.google.android.gms.common.util.b;
import com.google.android.gms.common.util.c;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;

/* JADX INFO: loaded from: classes4.dex */
public final class zzfb {
    private long zzb;
    private final b zze;
    private final Object zzc = new Object();
    private double zza = 60.0d;
    private final String zzd = "tracking";

    public zzfb(int i2, long j2, String str, b bVar) {
        this.zze = bVar;
    }

    public final boolean zza() {
        synchronized (this.zzc) {
            try {
                ((c) this.zze).getClass();
                long jCurrentTimeMillis = System.currentTimeMillis();
                double dMin = this.zza;
                if (dMin < 60.0d) {
                    double d2 = (jCurrentTimeMillis - this.zzb) / 2000.0d;
                    if (d2 > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                        dMin = Math.min(60.0d, dMin + d2);
                        this.zza = dMin;
                    }
                }
                this.zzb = jCurrentTimeMillis;
                if (dMin >= 1.0d) {
                    this.zza = dMin - 1.0d;
                    return true;
                }
                zzfc.zze("Excessive " + this.zzd + " detected; call ignored.");
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
