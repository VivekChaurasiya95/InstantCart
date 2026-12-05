package com.google.android.gms.internal.ads;

import com.google.ads.mediation.d;
import com.google.android.gms.ads.internal.client.zze;
import com.google.android.gms.ads.k;

/* JADX INFO: loaded from: classes4.dex */
public final class zzbak extends zzbat {
    private k zza;

    @Override // com.google.android.gms.internal.ads.zzbau
    public final void zzb() {
    }

    @Override // com.google.android.gms.internal.ads.zzbau
    public final void zzc() {
        k kVar = this.zza;
        if (kVar != null) {
            d dVar = (d) kVar;
            dVar.b.onAdClosed(dVar.f16604a);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbau
    public final void zzd(zze zzeVar) {
        if (this.zza != null) {
            zzeVar.a();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbau
    public final void zze() {
    }

    @Override // com.google.android.gms.internal.ads.zzbau
    public final void zzf() {
        k kVar = this.zza;
        if (kVar != null) {
            d dVar = (d) kVar;
            dVar.b.onAdOpened(dVar.f16604a);
        }
    }

    public final void zzg(k kVar) {
        this.zza = kVar;
    }
}
