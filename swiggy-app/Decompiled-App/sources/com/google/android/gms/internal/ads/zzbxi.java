package com.google.android.gms.internal.ads;

import com.google.ads.mediation.d;
import com.google.android.gms.ads.internal.client.zze;
import com.google.android.gms.ads.k;
import com.google.android.gms.ads.q;

/* JADX INFO: loaded from: classes4.dex */
public final class zzbxi extends zzbws {
    private k zza;
    private q zzb;

    public final void zzb(k kVar) {
        this.zza = kVar;
    }

    public final void zzc(q qVar) {
    }

    @Override // com.google.android.gms.internal.ads.zzbwt
    public final void zze() {
    }

    @Override // com.google.android.gms.internal.ads.zzbwt
    public final void zzf() {
    }

    @Override // com.google.android.gms.internal.ads.zzbwt
    public final void zzg() {
        k kVar = this.zza;
        if (kVar != null) {
            d dVar = (d) kVar;
            dVar.b.onAdClosed(dVar.f16604a);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbwt
    public final void zzh(int i2) {
    }

    @Override // com.google.android.gms.internal.ads.zzbwt
    public final void zzi(zze zzeVar) {
        if (this.zza != null) {
            zzeVar.a();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbwt
    public final void zzj() {
        k kVar = this.zza;
        if (kVar != null) {
            d dVar = (d) kVar;
            dVar.b.onAdOpened(dVar.f16604a);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbwt
    public final void zzk(zzbwn zzbwnVar) {
    }
}
