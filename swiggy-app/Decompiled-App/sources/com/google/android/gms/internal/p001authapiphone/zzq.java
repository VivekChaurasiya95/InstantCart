package com.google.android.gms.internal.p001authapiphone;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.i;
import com.google.android.play.core.appupdate.b;

/* JADX INFO: loaded from: classes4.dex */
final class zzq extends zzf {
    final /* synthetic */ i zza;

    public zzq(zzr zzrVar, i iVar) {
        this.zza = iVar;
    }

    @Override // com.google.android.gms.internal.p001authapiphone.zzg
    public final void zzb(Status status, boolean z) {
        b.G0(status, Boolean.valueOf(z), this.zza);
    }
}
