package com.google.android.gms.internal.time;

import com.google.android.gms.time.trustedtime.a;
import com.google.android.gms.time.trustedtime.c;
import defpackage.w;
import j$.time.Duration;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class zzbo implements c {
    private final zzaw zza;

    public zzbo(zzaw zzawVar) {
        Objects.requireNonNull(zzawVar);
        this.zza = zzawVar;
    }

    public static long[] zza(List list, long j2) {
        char c2;
        if (list.isEmpty()) {
            return new long[]{0, 0};
        }
        long jZzc = 0;
        char c3 = 1;
        long[] jArr = {0, 0};
        Iterator it = list.iterator();
        while (it.hasNext()) {
            zzm zzmVar = (zzm) it.next();
            if (Math.abs(jZzc) >= Math.abs(j2)) {
                break;
            }
            long jZzc2 = zzmVar.zza().zzc();
            if (Math.abs(jZzc) < Math.abs(jZzc2)) {
                if (Math.abs(jZzc2) >= Math.abs(j2)) {
                    break;
                }
                jZzc = jZzc2;
            }
            long jZzc3 = zzmVar.zzb().zzc();
            long jZzc4 = zzmVar.zzc().zzc();
            long jZzc5 = zzmVar.zzd().zzc();
            long jZza = zzbz.zza(jZzc, jZzc5);
            if (Math.abs(jZza) > Math.abs(j2)) {
                c2 = c3;
                jZzc = zzbz.zzc(j2, jZzc);
                double d2 = jZzc / jZzc5;
                jArr[0] = jArr[0] + ((long) ((int) (jZzc3 * d2)));
                jArr[c2] = jArr[c2] + ((long) ((int) (jZzc4 * d2)));
            } else {
                c2 = c3;
                jArr[0] = jArr[0] + jZzc3;
                jArr[c2] = jArr[c2] + jZzc4;
                jZzc = jZza;
            }
            it = it;
            c3 = c2;
        }
        return jArr;
    }

    private final a zzb(com.google.android.gms.time.a aVar) {
        long[] jArrZza;
        com.google.android.gms.time.a aVarZza = this.zza.zza();
        long jMillisBetween = aVarZza.f21823a.millisBetween(aVarZza, aVar);
        long jZza = zzbz.zza(this.zza.zzc().zza(), jMillisBetween);
        if (jMillisBetween > 0) {
            jArrZza = zza(this.zza.zzd(), jMillisBetween);
        } else {
            jArrZza = jMillisBetween < 0 ? zza(this.zza.zze(), jMillisBetween) : new long[]{0, 0};
        }
        long j2 = jArrZza[0];
        long j3 = jArrZza[1];
        long jZza2 = zzbz.zza(jZza, j2);
        Long lZzc = aVarZza.f21823a.zzc(aVarZza, aVar);
        return new a(this, jZza2, lZzc != null ? Long.valueOf(zzbz.zza(zzbz.zza(lZzc.longValue(), this.zza.zzb().zzc()), j3)) : null, aVar);
    }

    @Override // com.google.android.gms.time.trustedtime.c
    public final a computeCurrentInstant() {
        return zzb(this.zza.zza().f21823a.ticks());
    }

    @Override // com.google.android.gms.time.trustedtime.c
    public final a computeInstantAt(com.google.android.gms.time.a aVar) {
        return zzb(aVar);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || zzbo.class != obj.getClass()) {
            return false;
        }
        return Objects.equals(this.zza, ((zzbo) obj).zza);
    }

    @Override // com.google.android.gms.time.trustedtime.c
    public final Duration getAcquisitionEstimatedError() {
        zzg zzgVarZzb = this.zza.zzb();
        return Duration.ofSeconds(zzgVarZzb.zzb(), zzgVarZzb.zza());
    }

    @Override // com.google.android.gms.time.trustedtime.c
    public final long getAcquisitionEstimatedErrorMillis() {
        return this.zza.zzb().zzc();
    }

    @Override // com.google.android.gms.time.trustedtime.c
    public final com.google.android.gms.time.a getAcquisitionTicks() {
        return this.zza.zza();
    }

    public final int hashCode() {
        return Objects.hash(this.zza);
    }

    public final String toString() {
        return w.D("TimeSignalAdapter{internalTimeSignal=", String.valueOf(this.zza), "}");
    }
}
