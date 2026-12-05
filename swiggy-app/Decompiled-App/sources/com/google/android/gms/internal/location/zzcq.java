package com.google.android.gms.internal.location;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.location.LocationSettingsResult;
import com.google.android.gms.location.e;
import com.google.android.gms.tasks.i;
import com.google.android.play.core.appupdate.b;

/* JADX INFO: loaded from: classes4.dex */
final class zzcq extends zzr {
    final /* synthetic */ i zza;

    public zzcq(i iVar) {
        this.zza = iVar;
    }

    @Override // com.google.android.gms.internal.location.zzs
    public final void zzb(LocationSettingsResult locationSettingsResult) {
        Status status = locationSettingsResult.f21126a;
        e eVar = new e();
        eVar.f21147a = locationSettingsResult;
        b.G0(status, eVar, this.zza);
    }
}
