package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.nativead.i;
import com.google.android.gms.ads.nativead.j;
import com.google.android.gms.ads.nativead.k;

/* JADX INFO: loaded from: classes4.dex */
public final class zzbsy {
    private final j zza;
    private final i zzb;
    private k zzc;

    public zzbsy(j jVar, i iVar) {
    }

    public static /* bridge */ /* synthetic */ i zzc(zzbsy zzbsyVar) {
        zzbsyVar.getClass();
        return null;
    }

    public static /* bridge */ /* synthetic */ j zzd(zzbsy zzbsyVar) {
        zzbsyVar.getClass();
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final synchronized k zzf(zzbha zzbhaVar) {
        k kVar = this.zzc;
        if (kVar != null) {
            return kVar;
        }
        zzbsz zzbszVar = new zzbsz(zzbhaVar);
        this.zzc = zzbszVar;
        return zzbszVar;
    }

    public final zzbhk zza() {
        return null;
    }

    public final zzbhn zzb() {
        return new zzbsw(this, null);
    }
}
