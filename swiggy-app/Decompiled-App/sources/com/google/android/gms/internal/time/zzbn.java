package com.google.android.gms.internal.time;

import kotlinx.io.a;

/* JADX INFO: loaded from: classes4.dex */
public final class zzbn {
    private final zzai zza;

    public zzbn(zzk zzkVar) {
        this.zza = new zzai(zzkVar.zzb(), zzkVar.zza());
    }

    public final String toString() {
        return "TickerFactory";
    }

    public final zzav zza(int i2) {
        if (i2 == 1) {
            return this.zza;
        }
        a.m("Unknown ticker type: %d. Use one of the values defined at ParcelableTicks.TickerType", new Object[]{0});
        return null;
    }
}
