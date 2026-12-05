package com.google.android.gms.internal.location;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.i;
import com.google.android.play.core.appupdate.b;

/* JADX INFO: loaded from: classes4.dex */
final class zzae extends i {
    final /* synthetic */ com.google.android.gms.tasks.i zza;

    public zzae(zzag zzagVar, com.google.android.gms.tasks.i iVar) {
        this.zza = iVar;
    }

    @Override // com.google.android.gms.common.api.internal.j
    public final void onResult(Status status) {
        b.G0(status, null, this.zza);
    }
}
