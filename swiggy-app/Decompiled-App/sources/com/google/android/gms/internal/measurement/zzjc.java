package com.google.android.gms.internal.measurement;

import com.google.android.gms.dynamite.f;
import com.google.common.collect.ImmutableMultimap;

/* JADX INFO: loaded from: classes4.dex */
public final class zzjc {
    private final boolean zza;

    public zzjc(zzjf zzjfVar) {
        f.O(zzjfVar, "BuildInfo must be non-null");
        this.zza = !zzjfVar.zza();
    }

    public final boolean zza(String str) {
        f.O(str, "flagName must not be null");
        if (this.zza) {
            return ((ImmutableMultimap) zzje.zza.get()).c(str);
        }
        return true;
    }
}
