package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.formats.f;
import com.google.android.gms.ads.formats.g;

/* JADX INFO: loaded from: classes4.dex */
public final class zzbih {
    private final g zza;
    private final f zzb;
    private zzbhb zzc;

    public zzbih(g gVar, f fVar) {
        this.zza = gVar;
        this.zzb = fVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final synchronized zzbhb zzf(zzbha zzbhaVar) {
        zzbhb zzbhbVar = this.zzc;
        if (zzbhbVar != null) {
            return zzbhbVar;
        }
        zzbhb zzbhbVar2 = new zzbhb(zzbhaVar);
        this.zzc = zzbhbVar2;
        return zzbhbVar2;
    }

    public final zzbhk zzc() {
        zzbig zzbigVar = null;
        if (this.zzb == null) {
            return null;
        }
        return new zzbie(this, zzbigVar);
    }

    public final zzbhn zzd() {
        return new zzbif(this, null);
    }
}
