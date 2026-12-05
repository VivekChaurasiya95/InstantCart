package com.google.android.gms.internal.location;

import android.os.RemoteException;
import com.google.android.gms.common.api.i;
import com.google.android.gms.common.api.internal.s;
import com.google.android.gms.location.CurrentLocationRequest;
import com.google.android.gms.tasks.a;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class zzbh implements s {
    public final /* synthetic */ CurrentLocationRequest zza;
    public final /* synthetic */ a zzb;

    public /* synthetic */ zzbh(CurrentLocationRequest currentLocationRequest, a aVar) {
        this.zza = currentLocationRequest;
        this.zzb = aVar;
    }

    @Override // com.google.android.gms.common.api.internal.s
    public final void accept(Object obj, Object obj2) throws RemoteException {
        i iVar = zzbp.zzb;
        ((zzda) obj).zzs(this.zza, this.zzb, (com.google.android.gms.tasks.i) obj2);
    }
}
