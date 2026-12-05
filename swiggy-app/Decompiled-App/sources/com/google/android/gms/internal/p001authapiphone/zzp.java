package com.google.android.gms.internal.p001authapiphone;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.i;
import com.google.android.play.core.appupdate.b;

/* JADX INFO: loaded from: classes4.dex */
final class zzp extends zzd {
    final /* synthetic */ i zza;

    public zzp(zzr zzrVar, i iVar) {
        this.zza = iVar;
    }

    @Override // com.google.android.gms.internal.p001authapiphone.zze
    public final void zzb(Status status, int i2) {
        b.G0(status, Integer.valueOf(i2), this.zza);
    }
}
