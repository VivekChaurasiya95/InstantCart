package com.google.android.gms.internal.time;

import java.util.Collections;
import java.util.Comparator;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class zzgs {
    private static final Comparator zza = new zzgl();
    private static final zzgs zzb = new zzgs(new zzgq(Collections.EMPTY_LIST));
    private final zzgq zzc;

    private zzgs(zzgq zzgqVar) {
        this.zzc = zzgqVar;
    }

    public static zzgs zza() {
        return zzb;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof zzgs) && ((zzgs) obj).zzc.equals(this.zzc);
    }

    public final int hashCode() {
        return ~this.zzc.hashCode();
    }

    public final String toString() {
        return this.zzc.toString();
    }

    public final zzgs zzb(zzgs zzgsVar) {
        if (zzgsVar.zzc.isEmpty()) {
            return this;
        }
        return this.zzc.isEmpty() ? zzgsVar : new zzgs(new zzgq(this.zzc, zzgsVar.zzc));
    }

    public final Map zzd() {
        return this.zzc;
    }

    public final boolean zze() {
        return this.zzc.isEmpty();
    }
}
