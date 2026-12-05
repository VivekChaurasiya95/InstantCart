package com.google.android.gms.internal.gtm;

import defpackage.w;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class zzrv {
    private final List zza;
    private final Map zzb;
    private final String zzc;

    public /* synthetic */ zzrv(List list, Map map, String str, int i2, zzru zzruVar) {
        this.zza = Collections.unmodifiableList(list);
        this.zzb = Collections.unmodifiableMap(map);
        this.zzc = str;
    }

    public static zzrx zza() {
        return new zzrx(null);
    }

    public final String toString() {
        return w.n("Rules: ", String.valueOf(this.zza), "  Macros: ", String.valueOf(this.zzb));
    }

    public final String zzb() {
        return this.zzc;
    }

    public final List zzc() {
        return this.zza;
    }

    public final Map zzd() {
        return this.zzb;
    }
}
