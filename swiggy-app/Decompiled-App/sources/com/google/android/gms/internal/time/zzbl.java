package com.google.android.gms.internal.time;

import com.google.android.gms.time.trustedtime.b;
import com.google.android.gms.time.trustedtime.c;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
final class zzbl implements b {
    final /* synthetic */ zzbm zza;
    private final b zzb;

    public zzbl(zzbm zzbmVar, b bVar) {
        this.zza = zzbmVar;
        Objects.requireNonNull(bVar);
        this.zzb = bVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof zzbl) {
            return Objects.equals(this.zzb, ((zzbl) obj).zzb);
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.zzb);
    }

    @Override // com.google.android.gms.time.trustedtime.b
    public final void onNewTimeSignalAvailable(c cVar) {
        this.zzb.onNewTimeSignalAvailable(this.zza.zzb(cVar));
    }
}
