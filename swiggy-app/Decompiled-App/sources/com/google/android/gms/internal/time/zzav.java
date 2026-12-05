package com.google.android.gms.internal.time;

import androidx.annotation.NonNull;
import com.google.android.gms.time.a;
import com.google.gson.internal.c;
import com.newrelic.agent.android.util.Constants;
import j$.time.Duration;

/* JADX INFO: loaded from: classes4.dex */
public abstract class zzav {
    public final /* synthetic */ Duration durationBetween(a aVar, a aVar2) {
        return Duration.ofMillis(millisBetween(aVar, aVar2));
    }

    public abstract /* synthetic */ long elapsedRealtimeMillisForTicks(@NonNull a aVar);

    public abstract /* synthetic */ long elapsedRealtimeNanosForTicks(@NonNull a aVar);

    public abstract long millisBetween(@NonNull a aVar, @NonNull a aVar2);

    @NonNull
    public abstract a ticks();

    @NonNull
    public abstract /* synthetic */ a ticksForElapsedRealtimeMillis(long j2);

    @NonNull
    public abstract /* synthetic */ a ticksForElapsedRealtimeNanos(long j2);

    public abstract int zza();

    public abstract Long zzb();

    public final Long zzc(a aVar, a aVar2) {
        if (aVar.f21823a != aVar2.f21823a) {
            c.t("Ticks must be from the same origin");
            return null;
        }
        Long lZzb = zzb();
        if (lZzb != null) {
            long jAbs = Math.abs(millisBetween(aVar, aVar2));
            if (zza() != 0 || jAbs <= 86400000) {
                return Long.valueOf(zzbz.zzb(lZzb.longValue(), jAbs) / Constants.Network.MAX_PAYLOAD_SIZE);
            }
        }
        return null;
    }

    public final void zzd(a aVar) {
        if (aVar.f21823a == this) {
            return;
        }
        kotlinx.io.a.m("Ticks (%s) must be from this Ticker (%s)", new Object[]{aVar, this});
    }
}
