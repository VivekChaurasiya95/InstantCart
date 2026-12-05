package com.google.android.gms.internal.ads;

import android.os.Bundle;
import com.google.ads.mediation.e;
import com.google.android.gms.ads.formats.h;

/* JADX INFO: loaded from: classes4.dex */
public final class zzbik extends zzbht {
    private final h zza;

    public zzbik(h hVar) {
        this.zza = hVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbhu
    public final void zze(zzbia zzbiaVar) {
        zzbib zzbibVar = new zzbib(zzbiaVar);
        e eVar = (e) this.zza;
        eVar.getClass();
        com.google.ads.mediation.a aVar = new com.google.ads.mediation.a();
        aVar.f20241l = new Bundle();
        aVar.f20231a = zzbibVar.zzh();
        aVar.b = zzbibVar.zzk();
        aVar.f20232c = zzbibVar.zzf();
        aVar.f20233d = zzbibVar.zzb();
        aVar.f20234e = zzbibVar.zzg();
        aVar.f20235f = zzbibVar.zze();
        aVar.f20236g = zzbibVar.zzc();
        aVar.f20237h = zzbibVar.zzj();
        aVar.f20238i = zzbibVar.zzi();
        aVar.f20240k = zzbibVar.zzd();
        aVar.f20242m = true;
        aVar.n = true;
        aVar.f20239j = zzbibVar.zza();
        eVar.b.onAdLoaded(eVar.f16605a, aVar);
    }
}
