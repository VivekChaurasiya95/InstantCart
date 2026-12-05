package com.google.android.gms.internal.location;

import android.location.Location;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.i;
import com.google.android.play.core.appupdate.b;

/* JADX INFO: loaded from: classes4.dex */
final class zzcm extends zzp {
    final /* synthetic */ i zza;

    public zzcm(zzda zzdaVar, i iVar) {
        this.zza = iVar;
    }

    @Override // com.google.android.gms.internal.location.zzq
    public final void zzb(Status status, Location location) {
        b.G0(status, location, this.zza);
    }
}
