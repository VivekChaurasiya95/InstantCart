package com.google.android.gms.internal.location;

import android.os.RemoteException;
import com.google.android.gms.location.LocationCallback;
import com.google.android.gms.location.LocationResult;
import com.google.android.gms.tasks.i;
import in.swiggy.android.widget.list.expandable.cta.di.a;

/* JADX INFO: loaded from: classes4.dex */
final class zzcj extends LocationCallback {
    final /* synthetic */ i zza;
    final /* synthetic */ zzda zzb;

    public zzcj(zzda zzdaVar, i iVar) {
        this.zzb = zzdaVar;
        this.zza = iVar;
    }

    @Override // com.google.android.gms.location.LocationCallback
    public final void onLocationResult(LocationResult locationResult) {
        this.zza.d(locationResult.a());
        try {
            this.zzb.zzB(a.u(this, "GetCurrentLocation"), false, new i());
        } catch (RemoteException unused) {
        }
    }
}
