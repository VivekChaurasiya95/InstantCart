package com.google.android.gms.internal.ads;

import com.google.ads.mediation.e;
import com.google.android.gms.ads.formats.f;

/* JADX INFO: loaded from: classes4.dex */
final class zzbie extends zzbhj {
    final /* synthetic */ zzbih zza;

    public /* synthetic */ zzbie(zzbih zzbihVar, zzbig zzbigVar) {
        this.zza = zzbihVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbhk
    public final void zze(zzbha zzbhaVar, String str) {
        zzbih zzbihVar = this.zza;
        if (zzbihVar.zzb == null) {
            return;
        }
        f fVar = zzbihVar.zzb;
        e eVar = (e) fVar;
        eVar.b.zze(eVar.f16605a, zzbihVar.zzf(zzbhaVar), str);
    }
}
