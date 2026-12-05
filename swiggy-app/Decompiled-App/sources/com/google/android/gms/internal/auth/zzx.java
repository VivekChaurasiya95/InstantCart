package com.google.android.gms.internal.auth;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.i;

/* JADX INFO: loaded from: classes4.dex */
final class zzx extends i {
    final /* synthetic */ com.google.android.gms.tasks.i zza;

    public zzx(zzab zzabVar, com.google.android.gms.tasks.i iVar) {
        this.zza = iVar;
    }

    @Override // com.google.android.gms.common.api.internal.j
    public final void onResult(Status status) {
        zzab.zzf(status, null, this.zza);
    }
}
