package com.google.android.gms.internal.gtm;

import android.annotation.SuppressLint;
import com.google.android.gms.analytics.j;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class zzba extends j {
    private final Map zza = new HashMap(4);

    @SuppressLint({"UseSparseArrays"})
    public zzba() {
    }

    public final String toString() {
        HashMap map = new HashMap();
        for (Map.Entry entry : this.zza.entrySet()) {
            String strValueOf = String.valueOf(entry.getKey());
            map.put("metric".concat(strValueOf), entry.getValue());
        }
        return j.zza(map);
    }

    @Override // com.google.android.gms.analytics.j
    public final /* bridge */ /* synthetic */ void zzc(j jVar) {
        ((zzba) jVar).zza.putAll(this.zza);
    }

    public final Map zzd() {
        return Collections.unmodifiableMap(this.zza);
    }
}
