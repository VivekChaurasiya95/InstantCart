package com.google.android.gms.internal.location;

import android.os.RemoteException;
import com.google.android.gms.common.api.b;
import com.google.android.gms.common.api.n;
import com.google.android.gms.location.LocationCallback;
import in.swiggy.android.widget.list.expandable.cta.di.a;

/* JADX INFO: loaded from: classes4.dex */
final class zzap extends zzat {
    final /* synthetic */ LocationCallback zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzap(zzau zzauVar, n nVar, LocationCallback locationCallback) {
        super(nVar);
        this.zza = locationCallback;
    }

    @Override // com.google.android.gms.common.api.internal.d
    public final /* bridge */ /* synthetic */ void doExecute(b bVar) throws RemoteException {
        ((zzda) bVar).zzB(a.u(this.zza, "LocationCallback"), true, zzau.zza(this));
    }
}
