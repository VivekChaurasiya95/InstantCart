package com.google.android.gms.internal.gtm;

import com.google.android.gms.common.internal.c0;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class zzbz {
    private final String zza;
    private final String zzb;
    private final boolean zzc;
    private long zzd;
    private final Map zze;

    public zzbz(long j2, String str, String str2, boolean z, long j3, Map map) {
        c0.f(str);
        c0.f(str2);
        this.zza = str;
        this.zzb = str2;
        this.zzc = z;
        this.zzd = j3;
        if (map != null) {
            this.zze = new HashMap(map);
        } else {
            this.zze = Collections.EMPTY_MAP;
        }
    }

    public final long zza() {
        return this.zzd;
    }

    public final String zzb() {
        return this.zza;
    }

    public final String zzc() {
        return this.zzb;
    }

    public final Map zzd() {
        return this.zze;
    }

    public final void zze(long j2) {
        this.zzd = j2;
    }

    public final boolean zzf() {
        return this.zzc;
    }
}
