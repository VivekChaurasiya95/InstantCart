package com.google.android.gms.internal.time;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.i;
import com.google.android.play.core.appupdate.b;

/* JADX INFO: loaded from: classes4.dex */
final class zzaf extends zzap {
    final /* synthetic */ i zza;

    public zzaf(zzah zzahVar, i iVar) {
        this.zza = iVar;
    }

    @Override // com.google.android.gms.internal.time.zzaq
    public final void zzb(Status status, zzq zzqVar) {
        b.G0(status, zzqVar, this.zza);
    }
}
