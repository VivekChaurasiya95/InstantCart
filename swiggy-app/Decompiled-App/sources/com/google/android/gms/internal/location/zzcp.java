package com.google.android.gms.internal.location;

import android.os.RemoteException;
import com.google.android.gms.location.j;
import com.google.android.gms.tasks.i;
import com.google.android.play.core.appupdate.b;

/* JADX INFO: loaded from: classes4.dex */
final class zzcp extends zzj {
    final /* synthetic */ i zza;
    final /* synthetic */ j zzb;

    public zzcp(i iVar, j jVar) {
        this.zza = iVar;
        this.zzb = jVar;
    }

    @Override // com.google.android.gms.internal.location.zzk
    public final void zzd(zzg zzgVar) {
        b.G0(zzgVar.getStatus(), null, this.zza);
    }

    @Override // com.google.android.gms.internal.location.zzk
    public final void zze() throws RemoteException {
        this.zzb.zzf();
    }
}
