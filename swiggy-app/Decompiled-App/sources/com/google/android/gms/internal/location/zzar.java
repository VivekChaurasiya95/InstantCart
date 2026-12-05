package com.google.android.gms.internal.location;

import android.location.Location;
import android.os.RemoteException;
import com.google.android.gms.common.api.b;
import com.google.android.gms.common.api.n;

/* JADX INFO: loaded from: classes4.dex */
final class zzar extends zzat {
    final /* synthetic */ Location zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzar(zzau zzauVar, n nVar, Location location) {
        super(nVar);
        this.zza = location;
    }

    @Override // com.google.android.gms.common.api.internal.d
    public final /* bridge */ /* synthetic */ void doExecute(b bVar) throws RemoteException {
        ((zzda) bVar).zzz(this.zza, zzau.zza(this));
    }
}
