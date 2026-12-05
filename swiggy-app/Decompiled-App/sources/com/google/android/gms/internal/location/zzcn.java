package com.google.android.gms.internal.location;

import com.google.android.gms.tasks.i;
import com.google.android.play.core.appupdate.b;

/* JADX INFO: loaded from: classes4.dex */
final class zzcn extends zzj {
    final /* synthetic */ Object zza;
    final /* synthetic */ i zzb;

    public zzcn(Object obj, i iVar) {
        this.zza = obj;
        this.zzb = iVar;
    }

    @Override // com.google.android.gms.internal.location.zzk
    public final void zzd(zzg zzgVar) {
        b.G0(zzgVar.getStatus(), this.zza, this.zzb);
    }

    @Override // com.google.android.gms.internal.location.zzk
    public final void zze() {
    }
}
