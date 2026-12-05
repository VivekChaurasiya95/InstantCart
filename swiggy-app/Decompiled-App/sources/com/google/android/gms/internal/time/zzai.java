package com.google.android.gms.internal.time;

import android.os.SystemClock;
import com.google.android.gms.time.a;
import com.newrelic.agent.android.util.Constants;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class zzai extends zzav {
    private final Long zza;
    private final int zzb;

    public zzai(Long l2, int i2) {
        this.zza = l2;
        this.zzb = i2;
    }

    @Override // com.google.android.gms.internal.time.zzav
    public final long elapsedRealtimeMillisForTicks(a aVar) {
        zzd(aVar);
        return aVar.b;
    }

    @Override // com.google.android.gms.internal.time.zzav
    public final long elapsedRealtimeNanosForTicks(a aVar) {
        zzd(aVar);
        return zzbz.zzb(aVar.b, Constants.Network.MAX_PAYLOAD_SIZE);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof zzai) {
            return Objects.equals(this.zza, ((zzai) obj).zza);
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.zza);
    }

    @Override // com.google.android.gms.internal.time.zzav
    public final long millisBetween(a aVar, a aVar2) {
        zzd(aVar);
        zzd(aVar2);
        return zzbz.zzc(aVar2.b, aVar.b);
    }

    @Override // com.google.android.gms.internal.time.zzav
    public final a ticks() {
        return new a(this, SystemClock.elapsedRealtime());
    }

    @Override // com.google.android.gms.internal.time.zzav
    public final a ticksForElapsedRealtimeMillis(long j2) {
        return new a(this, j2);
    }

    @Override // com.google.android.gms.internal.time.zzav
    public final a ticksForElapsedRealtimeNanos(long j2) {
        return new a(this, j2 / Constants.Network.MAX_PAYLOAD_SIZE);
    }

    public final String toString() {
        return "BasicPhysicalTicker";
    }

    @Override // com.google.android.gms.internal.time.zzav
    public final int zza() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.time.zzav
    public final Long zzb() {
        return this.zza;
    }
}
