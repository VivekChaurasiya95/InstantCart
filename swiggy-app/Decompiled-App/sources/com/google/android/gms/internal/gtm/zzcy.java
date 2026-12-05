package com.google.android.gms.internal.gtm;

import android.os.Handler;
import com.google.android.gms.common.internal.c0;
import com.google.android.gms.common.util.c;

/* JADX INFO: loaded from: classes4.dex */
abstract class zzcy {
    private static volatile Handler zza;
    private final zzbx zzb;
    private final Runnable zzc;
    private volatile long zzd;

    public zzcy(zzbx zzbxVar) {
        c0.i(zzbxVar);
        this.zzb = zzbxVar;
        this.zzc = new zzcx(this);
    }

    private final Handler zzi() {
        Handler handler;
        if (zza != null) {
            return zza;
        }
        synchronized (zzcy.class) {
            try {
                if (zza == null) {
                    zza = new zzgc(this.zzb.zza().getMainLooper());
                }
                handler = zza;
            } catch (Throwable th) {
                throw th;
            }
        }
        return handler;
    }

    public abstract void zza();

    public final long zzb() {
        if (this.zzd == 0) {
            return 0L;
        }
        ((c) this.zzb.zzr()).getClass();
        return Math.abs(System.currentTimeMillis() - this.zzd);
    }

    public final void zze(long j2) {
        if (zzh()) {
            if (j2 < 0) {
                zzf();
                return;
            }
            ((c) this.zzb.zzr()).getClass();
            long jAbs = j2 - Math.abs(System.currentTimeMillis() - this.zzd);
            long j3 = jAbs >= 0 ? jAbs : 0L;
            zzi().removeCallbacks(this.zzc);
            if (zzi().postDelayed(this.zzc, j3)) {
                return;
            }
            this.zzb.zzm().zzJ("Failed to adjust delayed post. time", Long.valueOf(j3));
        }
    }

    public final void zzf() {
        this.zzd = 0L;
        zzi().removeCallbacks(this.zzc);
    }

    public final void zzg(long j2) {
        zzf();
        if (j2 >= 0) {
            ((c) this.zzb.zzr()).getClass();
            this.zzd = System.currentTimeMillis();
            if (zzi().postDelayed(this.zzc, j2)) {
                return;
            }
            this.zzb.zzm().zzJ("Failed to schedule delayed post. time", Long.valueOf(j2));
        }
    }

    public final boolean zzh() {
        return this.zzd != 0;
    }
}
