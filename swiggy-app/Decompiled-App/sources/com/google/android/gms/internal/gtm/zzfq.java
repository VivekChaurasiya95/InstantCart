package com.google.android.gms.internal.gtm;

import android.os.SystemClock;
import com.google.android.gms.common.internal.c0;
import com.google.android.gms.common.util.b;
import com.google.android.gms.common.util.c;

/* JADX INFO: loaded from: classes4.dex */
final class zzfq {
    private final b zza;
    private long zzb;

    public zzfq(b bVar, long j2) {
        c0.i(bVar);
        this.zza = bVar;
        this.zzb = j2;
    }

    public final void zza() {
        this.zzb = 0L;
    }

    public final void zzb() {
        ((c) this.zza).getClass();
        this.zzb = SystemClock.elapsedRealtime();
    }

    public final boolean zzc(long j2) {
        if (this.zzb == 0) {
            return true;
        }
        ((c) this.zza).getClass();
        return SystemClock.elapsedRealtime() - this.zzb > j2;
    }

    public zzfq(b bVar) {
        c0.i(bVar);
        this.zza = bVar;
    }
}
