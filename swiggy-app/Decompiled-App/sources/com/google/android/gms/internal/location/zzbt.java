package com.google.android.gms.internal.location;

import android.os.RemoteException;
import com.google.android.gms.common.api.b;
import com.google.android.gms.common.api.n;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
final class zzbt extends zzbu {
    final /* synthetic */ List zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzbt(zzbv zzbvVar, n nVar, List list) {
        super(nVar);
        this.zza = list;
    }

    @Override // com.google.android.gms.common.api.internal.d
    public final /* bridge */ /* synthetic */ void doExecute(b bVar) throws RemoteException {
        ((zzda) bVar).zzy(this.zza, zzbv.zza(this));
    }
}
