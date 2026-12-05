package com.google.android.gms.internal.time;

import android.annotation.SuppressLint;
import android.os.SystemClock;
import androidx.camera.camera2.internal.l;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.time.b;
import com.google.android.gms.time.trustedtime.c;
import j$.time.Instant;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class zzbm implements b {
    private final b zza;
    private final zzbw zzb;
    private final Object zzc = new Object();
    private zzbk zzd;

    public zzbm(b bVar, zzbw zzbwVar) {
        Objects.requireNonNull(bVar);
        this.zza = bVar;
        Objects.requireNonNull(zzbwVar);
        this.zzb = zzbwVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final zzbk zzb(c cVar) {
        zzbk zzbkVar;
        synchronized (this.zzc) {
            try {
                zzbk zzbkVar2 = this.zzd;
                if (zzbkVar2 == null || !cVar.equals(zzbkVar2.zza())) {
                    this.zzd = new zzbk(cVar, this.zzb);
                }
                zzbkVar = this.zzd;
            } catch (Throwable th) {
                throw th;
            }
        }
        return zzbkVar;
    }

    @Override // com.google.android.gms.time.b
    public final void addTimeSignalListener(com.google.android.gms.time.trustedtime.b bVar) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.zza.addTimeSignalListener(new zzbl(this, bVar));
        this.zzb.zzc(29805, 3, jCurrentTimeMillis, System.currentTimeMillis(), (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
    }

    @Override // com.google.android.gms.time.b
    @SuppressLint({"NewApi"})
    public final Instant computeCurrentInstant() {
        b bVar = this.zza;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long jCurrentTimeMillis = System.currentTimeMillis();
        Instant instantComputeCurrentInstant = bVar.computeCurrentInstant();
        this.zzb.zzc(29813, instantComputeCurrentInstant != null ? 2 : 1, jCurrentTimeMillis, System.currentTimeMillis(), (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
        return instantComputeCurrentInstant;
    }

    @Override // com.google.android.gms.time.b
    public final Long computeCurrentUnixEpochMillis() {
        b bVar = this.zza;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long jCurrentTimeMillis = System.currentTimeMillis();
        Long lComputeCurrentUnixEpochMillis = bVar.computeCurrentUnixEpochMillis();
        this.zzb.zzc(29814, lComputeCurrentUnixEpochMillis != null ? 2 : 1, jCurrentTimeMillis, System.currentTimeMillis(), (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
        return lComputeCurrentUnixEpochMillis;
    }

    @Override // com.google.android.gms.time.b
    public final Task<Void> dispose() {
        b bVar = this.zza;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long jCurrentTimeMillis = System.currentTimeMillis();
        Task<Void> taskDispose = bVar.dispose();
        this.zzb.zzc(29812, 3, jCurrentTimeMillis, System.currentTimeMillis(), (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
        return taskDispose;
    }

    @Override // com.google.android.gms.time.b
    public final c getLatestTimeSignal() {
        b bVar = this.zza;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long jCurrentTimeMillis = System.currentTimeMillis();
        c latestTimeSignal = bVar.getLatestTimeSignal();
        zzbk zzbkVarZzb = latestTimeSignal != null ? zzb(latestTimeSignal) : null;
        this.zzb.zzc(29804, zzbkVarZzb != null ? 2 : 1, jCurrentTimeMillis, System.currentTimeMillis(), (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
        return zzbkVarZzb;
    }

    @Override // com.google.android.gms.time.b
    public final void removeTimeSignalListener(com.google.android.gms.time.trustedtime.b bVar) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.zza.removeTimeSignalListener(new zzbl(this, bVar));
        this.zzb.zzc(29806, 3, jCurrentTimeMillis, System.currentTimeMillis(), (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
    }

    public final String toString() {
        return l.q("TelemetryTrustedTimeClientImpl{delegate=", String.valueOf(this.zza), ", trustedTimeTelemetryLogger=", String.valueOf(this.zzb), "}");
    }
}
