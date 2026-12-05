package com.google.android.gms.internal.location;

import android.os.RemoteException;
import com.google.android.gms.common.api.internal.o;
import com.google.android.gms.location.LocationAvailability;
import com.google.android.gms.location.LocationResult;
import com.google.android.gms.location.i;

/* JADX INFO: loaded from: classes4.dex */
final class zzcw extends i {
    private final zzcs zza;

    public zzcw(zzcs zzcsVar) {
        super("com.google.android.gms.location.ILocationCallback");
        this.zza = zzcsVar;
    }

    @Override // com.google.android.gms.location.j
    public final void zzd(LocationAvailability locationAvailability) throws RemoteException {
        this.zza.zza().c(new zzcu(this, locationAvailability));
    }

    @Override // com.google.android.gms.location.j
    public final void zze(LocationResult locationResult) throws RemoteException {
        this.zza.zza().c(new zzct(this, locationResult));
    }

    @Override // com.google.android.gms.location.j
    public final void zzf() {
        this.zza.zza().c(new zzcv(this));
    }

    public final zzcw zzg(o oVar) {
        this.zza.zzc(oVar);
        return this;
    }

    public final void zzh() {
        this.zza.zza().a();
    }
}
