package com.google.android.gms.internal.location;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.i;
import com.google.android.play.core.appupdate.b;

/* JADX INFO: loaded from: classes4.dex */
final class zzcl extends i {
    final /* synthetic */ Object zza;
    final /* synthetic */ com.google.android.gms.tasks.i zzb;

    public zzcl(zzda zzdaVar, Object obj, com.google.android.gms.tasks.i iVar) {
        this.zza = obj;
        this.zzb = iVar;
    }

    @Override // com.google.android.gms.common.api.internal.j
    public final void onResult(Status status) {
        b.G0(status, this.zza, this.zzb);
    }
}
