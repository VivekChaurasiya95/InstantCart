package com.google.android.gms.internal.location;

import android.os.RemoteException;
import com.google.android.gms.location.m;
import com.google.android.gms.tasks.i;
import com.google.android.play.core.appupdate.b;

/* JADX INFO: loaded from: classes4.dex */
final class zzco extends zzj {
    final /* synthetic */ i zza;
    final /* synthetic */ m zzb;

    public zzco(i iVar, m mVar) {
        this.zza = iVar;
        this.zzb = mVar;
    }

    @Override // com.google.android.gms.internal.location.zzk
    public final void zzd(zzg zzgVar) {
        b.G0(zzgVar.getStatus(), null, this.zza);
    }

    @Override // com.google.android.gms.internal.location.zzk
    public final void zze() throws RemoteException {
        this.zzb.zze();
    }
}
