package com.google.android.gms.internal.time;

import android.content.Context;
import android.os.SystemClock;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.j;
import com.google.android.gms.common.internal.MethodInvocation;
import com.google.android.gms.common.internal.TelemetryData;
import com.google.android.gms.common.internal.r;
import com.google.android.gms.common.internal.s;
import com.google.android.gms.common.internal.service.b;
import com.google.android.gms.tasks.e;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes4.dex */
public final class zzbw {
    private final r zza;
    private final AtomicLong zzb;

    private zzbw(Context context, String str) {
        this.zzb = new AtomicLong(-1L);
        this.zza = new b(context, null, b.f20792a, new s("trusted_time"), j.f20687c);
    }

    public static zzbw zza(Context context) {
        return new zzbw(context, "trusted_time");
    }

    public static void zzb(zzbw zzbwVar, long j2, Exception exc) {
        ConnectionResult connectionResult;
        if ((exc instanceof ApiException) && (connectionResult = ((ApiException) exc).f20577a.f20593d) != null && connectionResult.b == 24) {
            zzbwVar.zzb.set(j2);
        }
    }

    public final synchronized void zzc(int i2, int i3, long j2, long j3, int i4) {
        AtomicLong atomicLong = this.zzb;
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (atomicLong.get() == -1 || jElapsedRealtime - this.zzb.get() > 1800000) {
            r rVar = this.zza;
            if (rVar != null) {
                ((b) rVar).c(new TelemetryData(0, Arrays.asList(new MethodInvocation(i2, i3, 0, j2, j3, null, null, 0, i4)))).d(new e() { // from class: com.google.android.gms.internal.time.zzbv
                    @Override // com.google.android.gms.tasks.e
                    public final void onFailure(Exception exc) {
                        zzbw.zzb(this.zza, jElapsedRealtime, exc);
                    }
                });
            }
        }
    }

    private zzbw() {
        this.zzb = new AtomicLong(-1L);
        this.zza = null;
    }
}
