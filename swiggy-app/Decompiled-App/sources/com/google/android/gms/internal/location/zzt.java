package com.google.android.gms.internal.location;

import android.app.PendingIntent;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.b;
import com.google.android.gms.common.api.n;
import com.google.android.gms.common.internal.c0;

/* JADX INFO: loaded from: classes4.dex */
final class zzt extends zzv {
    final /* synthetic */ long zza;
    final /* synthetic */ PendingIntent zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzt(zzw zzwVar, n nVar, long j2, PendingIntent pendingIntent) {
        super(nVar);
        this.zza = j2;
        this.zzb = pendingIntent;
    }

    @Override // com.google.android.gms.common.api.internal.d
    public final /* bridge */ /* synthetic */ void doExecute(b bVar) throws RemoteException {
        zzf zzfVar = (zzf) bVar;
        long j2 = this.zza;
        PendingIntent pendingIntent = this.zzb;
        c0.i(pendingIntent);
        c0.b(j2 >= 0, "detectionIntervalMillis must be >= 0");
        ((zzo) zzfVar.getService()).zzr(j2, true, pendingIntent);
        setResult(Status.f20586e);
    }
}
