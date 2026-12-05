package com.google.android.gms.internal.gtm;

import com.google.android.gms.analytics.j;
import com.google.android.gms.common.internal.c0;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class zzbb extends j {
    private final Map zza = new HashMap();

    public final String toString() {
        return j.zza(this.zza);
    }

    @Override // com.google.android.gms.analytics.j
    public final /* bridge */ /* synthetic */ void zzc(j jVar) {
        zzbb zzbbVar = (zzbb) jVar;
        c0.i(zzbbVar);
        zzbbVar.zza.putAll(this.zza);
    }

    public final Map zzd() {
        return Collections.unmodifiableMap(this.zza);
    }

    public final void zze(String str, String str2) {
        c0.f(str);
        if (str != null && str.startsWith("&")) {
            str = str.substring(1);
        }
        c0.g(str, "Name can not be empty or \"&\"");
        this.zza.put(str, str2);
    }
}
