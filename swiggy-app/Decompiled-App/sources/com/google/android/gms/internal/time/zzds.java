package com.google.android.gms.internal.time;

/* JADX INFO: loaded from: classes4.dex */
final class zzds extends zzdw {
    final /* synthetic */ zzdw zza;
    final /* synthetic */ zzdw zzb;

    public zzds(zzdw zzdwVar, zzdw zzdwVar2) {
        this.zza = zzdwVar;
        this.zzb = zzdwVar2;
    }

    @Override // com.google.android.gms.internal.time.zzdw
    public final void zzb() {
        try {
            this.zza.zzb();
        } finally {
            this.zzb.zzb();
        }
    }
}
