package com.google.android.gms.internal.time;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.i;
import com.google.android.play.core.appupdate.b;

/* JADX INFO: loaded from: classes4.dex */
final class zzae extends zzar {
    final /* synthetic */ i zza;

    public zzae(zzah zzahVar, i iVar) {
        this.zza = iVar;
    }

    @Override // com.google.android.gms.internal.time.zzas
    public final void zzb(Status status, zzk zzkVar) {
        b.G0(status, zzkVar, this.zza);
    }
}
