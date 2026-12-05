package com.google.android.gms.internal.time;

import android.os.SystemClock;
import androidx.camera.camera2.internal.l;
import com.google.android.gms.time.trustedtime.a;
import com.google.android.gms.time.trustedtime.c;
import j$.time.Duration;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class zzbk implements c {
    private final c zza;
    private final zzbw zzb;

    public zzbk(c cVar, zzbw zzbwVar) {
        Objects.requireNonNull(cVar);
        this.zza = cVar;
        Objects.requireNonNull(zzbwVar);
        this.zzb = zzbwVar;
    }

    @Override // com.google.android.gms.time.trustedtime.c
    public final a computeCurrentInstant() {
        zzbk zzbkVar;
        a aVar;
        c cVar = this.zza;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long jCurrentTimeMillis = System.currentTimeMillis();
        a aVarComputeCurrentInstant = cVar.computeCurrentInstant();
        if (aVarComputeCurrentInstant != null) {
            zzbkVar = this;
            aVar = new a(zzbkVar, aVarComputeCurrentInstant.b, aVarComputeCurrentInstant.f21826c, aVarComputeCurrentInstant.f21827d);
        } else {
            zzbkVar = this;
            aVar = null;
        }
        a aVar2 = aVar;
        zzbkVar.zzb.zzc(29817, 2, jCurrentTimeMillis, System.currentTimeMillis(), (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
        return aVar2;
    }

    @Override // com.google.android.gms.time.trustedtime.c
    public final a computeInstantAt(com.google.android.gms.time.a aVar) {
        zzbk zzbkVar;
        a aVar2;
        c cVar = this.zza;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long jCurrentTimeMillis = System.currentTimeMillis();
        a aVarComputeInstantAt = cVar.computeInstantAt(aVar);
        if (aVarComputeInstantAt != null) {
            zzbkVar = this;
            aVar2 = new a(zzbkVar, aVarComputeInstantAt.b, aVarComputeInstantAt.f21826c, aVarComputeInstantAt.f21827d);
        } else {
            zzbkVar = this;
            aVar2 = null;
        }
        a aVar3 = aVar2;
        zzbkVar.zzb.zzc(29818, 2, jCurrentTimeMillis, System.currentTimeMillis(), (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
        return aVar3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof zzbk) {
            return Objects.equals(this.zza, ((zzbk) obj).zza);
        }
        return false;
    }

    @Override // com.google.android.gms.time.trustedtime.c
    public final Duration getAcquisitionEstimatedError() {
        this.zzb.zzc(29820, 2, System.currentTimeMillis(), System.currentTimeMillis(), -1);
        return this.zza.getAcquisitionEstimatedError();
    }

    @Override // com.google.android.gms.time.trustedtime.c
    public final long getAcquisitionEstimatedErrorMillis() {
        this.zzb.zzc(29819, 2, System.currentTimeMillis(), System.currentTimeMillis(), -1);
        return this.zza.getAcquisitionEstimatedErrorMillis();
    }

    @Override // com.google.android.gms.time.trustedtime.c
    public final com.google.android.gms.time.a getAcquisitionTicks() {
        this.zzb.zzc(29821, 2, System.currentTimeMillis(), System.currentTimeMillis(), -1);
        return this.zza.getAcquisitionTicks();
    }

    public final int hashCode() {
        return Objects.hash(this.zza);
    }

    public final String toString() {
        return l.q("TelemetryTimeSignal{delegate=", String.valueOf(this.zza), ", trustedTimeTelemetryLogger=", String.valueOf(this.zzb), "}");
    }

    public final c zza() {
        return this.zza;
    }
}
