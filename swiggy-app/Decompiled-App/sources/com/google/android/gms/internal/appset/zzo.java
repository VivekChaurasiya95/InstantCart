package com.google.android.gms.internal.appset;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.i;
import com.google.android.play.core.appupdate.b;

/* JADX INFO: loaded from: classes.dex */
final class zzo extends zze {
    final /* synthetic */ i zza;

    public zzo(zzp zzpVar, i iVar) {
        this.zza = iVar;
    }

    @Override // com.google.android.gms.internal.appset.zzf
    public final void zzb(Status status, com.google.android.gms.appset.zzc zzcVar) {
        b.G0(status, zzcVar != null ? new com.google.android.gms.appset.b(zzcVar.f20328a, zzcVar.b) : null, this.zza);
    }
}
